package pl.es8it.mas.autotests.common.steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import pl.es8it.mas.contract.core.dto.ErrorResponseDTO;

public class ErrorSteps {

    @Then("the error details are returned")
    public void theErrorDetailsAreReturned(@Transpose ErrorResponseDTO expectedError) {
        throw new PendingException("Pending implementation");
    }
}
