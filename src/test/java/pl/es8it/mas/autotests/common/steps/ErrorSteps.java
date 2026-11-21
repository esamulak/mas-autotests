package pl.es8it.mas.autotests.common.steps;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import pl.es8it.mas.autotests.common.context.ScenarioContext;
import pl.es8it.mas.contract.core.dto.ErrorResponseDTO;

import static org.assertj.core.api.Assertions.assertThat;
import static pl.es8it.mas.autotests.common.config.TechnicalConfiguration.Property.ENDPOINTS_RESPONSE_ERROR_CODE_PATTERN;
import static pl.es8it.mas.autotests.common.config.TechnicalConfiguration.getString;
import static pl.es8it.mas.autotests.common.mapper.JsonMapper.fromJson;

public class ErrorSteps {

    private final ScenarioContext scenarioContext;

    public ErrorSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Then("the error details are returned")
    public void theErrorDetailsAreReturned(@Transpose ErrorResponseDTO expectedError) {
        var response = scenarioContext.getResponse();

        assertThat(response.statusCode())
                .as("HTTP status, response body: %s", response.asString())
                .isGreaterThanOrEqualTo(500);

        var error = fromJson(response.asString(), ErrorResponseDTO.class);
        assertThat(error.getErrorMessage())
                .isEqualTo(expectedError.getErrorMessage());
        assertThat(error.getErrorCode())
                .matches(getString(ENDPOINTS_RESPONSE_ERROR_CODE_PATTERN));
    }
}
