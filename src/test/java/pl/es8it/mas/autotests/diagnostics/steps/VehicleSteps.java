package pl.es8it.mas.autotests.diagnostics.steps;

import io.cucumber.java.en.Given;
import pl.es8it.mas.autotests.common.context.ScenarioContext;
import pl.es8it.mas.autotests.diagnostics.client.VehicleSimulatorClient;
import pl.es8it.mas.contract.vehicle.dto.IgnitionStatusDTO;
import pl.es8it.mas.contract.vehicle.dto.VehicleErrorResponseDTO;
import pl.es8it.mas.contract.vehicle.dto.VehicleIgnitionResponseDTO;

import static java.net.HttpURLConnection.HTTP_GATEWAY_TIMEOUT;
import static java.net.HttpURLConnection.HTTP_INTERNAL_ERROR;
import static java.net.HttpURLConnection.HTTP_UNAVAILABLE;
import static pl.es8it.mas.autotests.common.config.TechnicalRequirements.getEndpointsResponseTimeout;

public class VehicleSteps {

    private static final int TIMEOUT_EXCEEDING_FACTOR = 2;
    private static final String VEHICLE_INTERNAL_ERROR_CODE = "VEHERR-0001T";
    private static final String VEHICLE_INTERNAL_ERROR_MESSAGE = "Vehicle software error";

    private final VehicleSimulatorClient vehicleSimulator;
    private final ScenarioContext scenarioContext;

    public VehicleSteps(VehicleSimulatorClient vehicleSimulator, ScenarioContext scenarioContext) {
        this.vehicleSimulator = vehicleSimulator;
        this.scenarioContext = scenarioContext;
    }

    @Given("the vehicle reports the ignition {}")
    public void theVehicleReportsTheIgnition(IgnitionStatusDTO status) {
        var ignition = new VehicleIgnitionResponseDTO();
        ignition.setStatus(status);
        vehicleSimulator.reportIgnition(ignition);
    }

    @Given("the vehicle is not connected")
    public void theVehicleIsNotConnected() {
        vehicleSimulator.disconnect();
        scenarioContext.setExpectedErrorStatus(HTTP_UNAVAILABLE);
    }

    @Given("the vehicle reports an internal error")
    public void theVehicleReportsAnInternalError() {
        var error = new VehicleErrorResponseDTO();
        error.setErrorCode(VEHICLE_INTERNAL_ERROR_CODE);
        error.setErrorMessage(VEHICLE_INTERNAL_ERROR_MESSAGE);
        vehicleSimulator.reportError(error);
        scenarioContext.setExpectedErrorStatus(HTTP_INTERNAL_ERROR);
    }

    @Given("the vehicle takes too long to respond")
    public void theVehicleTakesTooLongToRespond() {
        var ignition = new VehicleIgnitionResponseDTO();
        ignition.setStatus(IgnitionStatusDTO.ON);
        var delay = getEndpointsResponseTimeout().multipliedBy(TIMEOUT_EXCEEDING_FACTOR);
        vehicleSimulator.reportIgnitionWithDelay(delay, ignition);
        scenarioContext.setExpectedErrorStatus(HTTP_GATEWAY_TIMEOUT);
    }

    @Given("the vehicle reports an invalid data error")
    public void theVehicleReportsAnInvalidDataError() {
        vehicleSimulator.reportIgnition(new VehicleIgnitionResponseDTO());
        scenarioContext.setExpectedErrorStatus(HTTP_INTERNAL_ERROR);
    }
}
