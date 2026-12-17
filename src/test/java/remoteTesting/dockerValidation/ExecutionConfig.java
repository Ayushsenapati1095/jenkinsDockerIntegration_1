package remoteTesting.dockerValidation;

public class ExecutionConfig {

    public static String getBrowser() {

        String browser = System.getProperty(
                "browser", "chrome").toLowerCase();

        if (!browser.equals("chrome")
                && !browser.equals("firefox")) {

            throw new IllegalArgumentException(
                    "Unsupported browser: " + browser);
        }

        return browser;
    }

    public static int getThreadCount() {

        int threads = Integer.parseInt(
                System.getProperty("threads", "3"));

        if (threads < 1 || threads > 5) {

            throw new IllegalArgumentException(
                    "Thread count must be between 1 and 5");
        }

        return threads;
    }

    public static String getTestSuite() {

        String suite = System.getProperty(
                "suite", "regression").toLowerCase();

        if (!suite.equals("smoke")
                && !suite.equals("sanity")
                && !suite.equals("regression")) {

            throw new IllegalArgumentException(
                    "Unsupported test suite: " + suite);
        }

        return suite;
    }
}