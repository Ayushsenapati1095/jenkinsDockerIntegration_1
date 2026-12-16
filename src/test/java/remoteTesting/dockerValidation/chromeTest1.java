package remoteTesting.dockerValidation;

import java.io.File;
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

    @BeforeTest
    public void startDockerScale()
            throws IOException, InterruptedException {

        File fi = new File("output.txt");

        if (fi.delete()) {
            System.out.println("File deleted successfully");
        }

        System.out.println("Starting and scaling Docker containers");

        startDocker s = new startDocker();
        s.startFile();

        System.out.println("Docker setup completed");
    }

    @AfterTest(alwaysRun = true)
    public void stopDockerDeleteFile()
            throws IOException, InterruptedException {

        System.out.println("Stopping Docker containers");

        stopDocker d = new stopDocker();
        d.stopFile();

        System.out.println("Docker teardown completed");
    }

    @Test
    public void test1() throws MalformedURLException {

    	String browser = System.getProperty("browser", "chrome");

    	DesiredCapabilities cap;

    	switch (browser.toLowerCase()) {

    	    case "chrome":
    	        cap = DesiredCapabilities.chrome();
    	        break;

    	    case "firefox":
    	        cap = DesiredCapabilities.firefox();
    	        break;

    	    default:
    	        throw new IllegalArgumentException(
    	            "Unsupported browser: " + browser
    	        );
    	}

    	System.out.println("Executing test on: " + browser);

        URL u = new URL("http://localhost:4444/wd/hub");

        System.out.println("Test 1: Creating browser session");

        RemoteWebDriver driver = new RemoteWebDriver(u, cap);

        try {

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