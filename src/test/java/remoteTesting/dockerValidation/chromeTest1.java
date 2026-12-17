package remoteTesting.dockerValidation;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class chromeTest1 {

	@BeforeTest(alwaysRun = true)
    public void startDockerScale()
            throws IOException, InterruptedException {

        System.out.println("Starting Docker infrastructure");

        startDocker s = new startDocker();
        s.startFile();
    }

    @AfterTest(alwaysRun = true)
    public void stopDockerContainers()
            throws IOException, InterruptedException {

        System.out.println("Stopping Docker infrastructure");

        stopDocker d = new stopDocker();
        d.stopFile();
    }

    @Test(groups = {"smoke", "sanity", "regression"})
    public void test1() throws MalformedURLException  {

        String browser = ExecutionConfig.getBrowser();

        DesiredCapabilities cap;

        switch (browser) {

            case "chrome":
                cap = DesiredCapabilities.chrome();
                break;

            case "firefox":
                cap = DesiredCapabilities.firefox();
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
        }

        URL u = new URL("http://localhost:4444/wd/hub");

        System.out.println("Test 1: Creating browser session");

        RemoteWebDriver driver = new RemoteWebDriver(u, cap);

        try {

            System.out.println("Actual Browser: " +
                    driver.getCapabilities().getBrowserName());

            System.out.println("Thread ID: " +
                    Thread.currentThread().threadId());

            driver.manage().timeouts()
                  .pageLoadTimeout(30, TimeUnit.SECONDS);

            System.out.println("Test 1: Opening Google");

            driver.get("https://www.google.com");

            System.out.println("Test 1: Google loaded successfully");

            System.out.println(driver.getTitle());

        } finally {

            driver.quit();

            System.out.println("Test 1: Browser session closed");
        }
    }
}