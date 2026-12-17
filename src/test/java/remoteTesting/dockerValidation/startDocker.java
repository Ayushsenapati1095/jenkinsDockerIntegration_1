package remoteTesting.dockerValidation;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.json.Json;

public class startDocker {

    public void startFile()
            throws IOException, InterruptedException {

        String browser = ExecutionConfig.getBrowser();

        int threads = ExecutionConfig.getThreadCount();

        int chromeNodes = browser.equals("chrome")
                ? threads : 0;

        int firefoxNodes = browser.equals("firefox")
                ? threads : 0;

        System.out.println("Browser: " + browser);
        System.out.println("Thread Count: " + threads);
        System.out.println("Chrome Nodes: " + chromeNodes);
        System.out.println("Firefox Nodes: " + firefoxNodes);

        DockerCommands.execute(
                "docker",
                "compose",
                "-f",
                "docker-compose.yaml",
                "up",
                "-d",
                "--scale",
                "chrome=" + chromeNodes,
                "--scale",
                "firefox=" + firefoxNodes
        );

        waitForGrid(threads);

        System.out.println("Docker setup completed");
    }

    private void waitForGrid(int requiredSlots)
            throws IOException, InterruptedException {

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                    "http://localhost:4444/grid/api/hub"
                    + "?configuration=slotCounts"))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();

        long deadline = System.nanoTime()
                + Duration.ofMinutes(2).toNanos();

        while (System.nanoTime() < deadline) {

            try {

                HttpResponse<String> response =
                        client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                        );

                if (response.statusCode() == 200) {

                    Map<?, ?> result = new Json()
                            .toType(response.body(), Map.class);

                    if (Boolean.TRUE.equals(result.get("success"))
                            && result.get("slotCounts")
                            instanceof Map<?, ?> slots
                            && slots.get("free")
                            instanceof Number free) {

                        int availableSlots = free.intValue();

                        System.out.println(
                            "Available Grid slots: "
                            + availableSlots);

                        if (availableSlots >= requiredSlots) {

                            System.out.println(
                                "Selenium Grid is ready");

                            return;
                        }
                    }
                }

            } catch (IOException e) {

                System.out.println(
                        "Waiting for Selenium Grid...");
            }

            Thread.sleep(3000);
        }

        throw new IllegalStateException(
                "Selenium Grid did not become ready");
    }
}