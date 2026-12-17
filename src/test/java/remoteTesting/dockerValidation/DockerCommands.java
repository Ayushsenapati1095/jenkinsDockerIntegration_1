package remoteTesting.dockerValidation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

public class DockerCommands {

    public static void execute(String... command)
            throws IOException, InterruptedException {

        System.out.println("Executing: " 
                + String.join(" ", command));

        Path log = Files.createTempFile("docker-", ".log");

        Process process = null;

        try {

            ProcessBuilder builder =
                    new ProcessBuilder(command);

            builder.redirectErrorStream(true);
            builder.redirectOutput(log.toFile());

            process = builder.start();

            boolean completed =
                    process.waitFor(5, TimeUnit.MINUTES);

            if (!completed) {

                throw new IOException(
                        "Docker command timed out");
            }

            int exitCode = process.exitValue();

            System.out.println(Files.readString(log));

            System.out.println("Exit code: " + exitCode);

            if (exitCode != 0) {

                throw new IOException(
                        "Docker command failed");
            }

        } finally {

            if (process != null && process.isAlive()) {

                process.destroyForcibly();
                process.waitFor(5, TimeUnit.SECONDS);
            }

            Files.deleteIfExists(log);
        }
    }
}