package remoteTesting.dockerValidation;

import java.io.IOException;

public class stopDocker {

    public void stopFile()
            throws IOException, InterruptedException {

        System.out.println("Stopping Docker containers");

        DockerCommands.execute(
                "docker",
                "compose",
                "-f",
                "docker-compose.yaml",
                "down"
        );

        System.out.println("Docker containers stopped successfully");
    }
}