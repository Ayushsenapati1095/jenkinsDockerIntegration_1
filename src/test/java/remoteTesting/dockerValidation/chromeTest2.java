package remoteTesting.dockerValidation;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class chromeTest2 {

	@Test(groups = {"sanity", "regression"})
	public void test2() throws MalformedURLException {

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

        System.out.println("Test 2: Creating browser session");

        RemoteWebDriver driver = new RemoteWebDriver(u, cap);

        try {

            System.out.println("Test 2: Actual Browser: " +
                    driver.getCapabilities().getBrowserName());

            System.out.println("Test 2: Thread ID: " +
                    Thread.currentThread().threadId());

            driver.manage().timeouts()
                  .pageLoadTimeout(30, TimeUnit.SECONDS);

            System.out.println("Test 2: Opening Gmail");

            driver.get("https://www.gmail.com");

            System.out.println("Test 2: Gmail loaded successfully");

            System.out.println(driver.getTitle());

        } finally {

            driver.quit();

            System.out.println("Test 2: Browser session closed");
        }
    }
}