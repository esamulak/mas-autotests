package pl.es8it.mas.autotests;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("requirements.functional")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "pl.es8it.mas.autotests")
public class RunCucumberTest {

}
