package pl.es8it.mas.autotests.diagnostics.steps;

import io.cucumber.java.en.Given;
import pl.es8it.mas.contract.vehicle.dto.IgnitionStatus;
import pl.es8it.mas.contract.vehicle.dto.VehicleIgnitionDTO;

import static com.github.tomakehurst.wiremock.client.WireMock.badRequest;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.ok;
import static com.github.tomakehurst.wiremock.client.WireMock.okJson;
import static com.github.tomakehurst.wiremock.client.WireMock.serverError;
import static com.github.tomakehurst.wiremock.client.WireMock.serviceUnavailable;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static pl.es8it.mas.autotests.common.config.TechnicalConfiguration.Property.ENDPOINTS_RESPONSE_TIMEOUT;
import static pl.es8it.mas.autotests.common.config.TechnicalConfiguration.getLong;
import static pl.es8it.mas.autotests.common.mapper.JsonMapper.toJson;
import static pl.es8it.mas.contract.vehicle.VehicleApi.PATH_FETCH_IGNITION_STATUS;

public class VehicleSteps {

    private static final int TIMEOUT_EXCEEDING_FACTOR = 2;

    @Given("the vehicle reports the ignition {}")
    public void theVehicleReportsTheIgnition(IgnitionStatus status) {
        var jsonResponse = toJson(new VehicleIgnitionDTO(status));
        stubFor(get(PATH_FETCH_IGNITION_STATUS)
                .willReturn(okJson(jsonResponse)));
    }

    @Given("the vehicle is not connected")
    public void theVehicleIsNotConnected() {
        stubFor(get(PATH_FETCH_IGNITION_STATUS)
                .willReturn(serviceUnavailable()));
    }

    @Given("the vehicle reports an internal error")
    public void theVehicleReportsAnInternalError() {
        stubFor(get(PATH_FETCH_IGNITION_STATUS)
                .willReturn(serverError()));
    }

    @Given("the vehicle takes too long to respond")
    public void theVehicleTakesTooLongToRespond() {
        var delay = Math.toIntExact(getLong(ENDPOINTS_RESPONSE_TIMEOUT) * TIMEOUT_EXCEEDING_FACTOR);
        stubFor(get(PATH_FETCH_IGNITION_STATUS)
                .willReturn(ok().withFixedDelay(delay)));
    }

    @Given("the vehicle reports an invalid data error")
    public void theVehicleReportsAnInvalidDataError() {
        stubFor(get(PATH_FETCH_IGNITION_STATUS)
                .willReturn(badRequest()));
    }
}
