package remoteTesting.dockerValidation;

import java.util.List;

import org.testng.IAlterSuiteListener;
import org.testng.xml.XmlSuite;

public class SuiteConfigListener
        implements IAlterSuiteListener {

    @Override
    public void alter(List<XmlSuite> suites) {

        int threads = ExecutionConfig.getThreadCount();

        for (XmlSuite suite : suites) {

            suite.setThreadCount(threads);

            System.out.println(
                    "Configured TestNG threads: " + threads);
        }
    }
}