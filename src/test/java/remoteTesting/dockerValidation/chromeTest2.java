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