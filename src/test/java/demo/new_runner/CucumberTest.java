package demo.new_runner;

import io.cucumber.core.options.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = Constants.GLUE_PROPERTY_NAME, value = "demo.step,demo.hooks")
//@ConfigurationParameter(key = Constants.GLUE_PROPERTY_NAME, value = "demo.steps,demo.hooks")
//@FullRegression, @Regression, @Smoke, @Account, @Opportunity, @Filter
@ConfigurationParameter(key = Constants.FILTER_TAGS_PROPERTY_NAME, value = "@OnlyThis")
@ConfigurationParameter(key = Constants.EXECUTION_DRY_RUN_PROPERTY_NAME, value = "false")
@ConfigurationParameter(key = Constants.PLUGIN_PROPERTY_NAME, value = "pretty, io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm, json:target/cucumber-reports/CucumberTestReport.json")
public class CucumberTest {


}