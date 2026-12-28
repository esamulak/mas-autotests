package pl.es8it.mas.autotests.common.context;

import io.restassured.response.Response;

public class ScenarioContext {

    private Response response;
    private Integer expectedErrorStatus;

    public void setResponse(Response response) {
        this.response = response;
    }

    public Response getResponse() {
        if (response == null) {
            throw new IllegalStateException("No request has been sent in this scenario");
        }
        return response;
    }

    public void setExpectedErrorStatus(int expectedErrorStatus) {
        this.expectedErrorStatus = expectedErrorStatus;
    }

    public int getExpectedErrorStatus() {
        if (expectedErrorStatus == null) {
            throw new IllegalStateException("No error is expected in this scenario");
        }
        return expectedErrorStatus;
    }
}
