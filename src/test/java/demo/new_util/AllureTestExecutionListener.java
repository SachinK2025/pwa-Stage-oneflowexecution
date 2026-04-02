package demo.new_util;

import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestPlan;

public class AllureTestExecutionListener implements TestExecutionListener {
    @Override
    public void testPlanExecutionFinished(TestPlan testPlan) {
        // Check a system property or environment variable
        String skipAllure = System.getProperty("skipAllure", "false"); // Default to "false"

        if ("true".equalsIgnoreCase(skipAllure)) {
            System.out.println("Skipping sending Allure results as 'skipAllure' is set to true.");
            return;
        }

        System.out.println("Test execution finished. Sending Allure results...");
        new AllureService().sendAllureResultsAndGenerateReport();
    }
}
