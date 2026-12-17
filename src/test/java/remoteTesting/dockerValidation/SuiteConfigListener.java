package remoteTesting.dockerValidation;

import java.util.List;

import org.testng.IAlterSuiteListener;
import org.testng.xml.XmlSuite;

public class SuiteConfigListener
        implements IAlterSuiteListener {

    @Override
    public void alter(List<XmlSuite> suites) {

        int threads = ExecutionConfig.getThreadCount();

        String testSuite = ExecutionConfig.getTestSuite();

        for (XmlSuite suite : suites) {

            suite.setThreadCount(threads);

            suite.setIncludedGroups(
                    List.of(testSuite));

            System.out.println(
                    "Configured TestNG threads: "
                    + threads);

            System.out.println(
                    "Selected TestNG group: "
                    + testSuite);
        }
    }
}