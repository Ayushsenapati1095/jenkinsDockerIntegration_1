package remoteTesting.dockerValidation;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class chromeTest2 {

    @Test
    public void test2() throws MalformedURLException {

        DesiredCapabilities cap = DesiredCapabilities.chrome();

        URL u = new URL("http://localhost:4444/wd/hub");

        System.out.println("Test 2: Creating browser session");

        RemoteWebDriver driver = new RemoteWebDriver(u, cap);

        try {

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