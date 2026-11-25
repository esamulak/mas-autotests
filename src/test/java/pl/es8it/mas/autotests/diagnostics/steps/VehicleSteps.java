package pl.es8it.mas.autotests.diagnostics.steps;

import io.cucumber.java.en.Given;
import pl.es8it.mas.autotests.diagnostics.client.VehicleSimulator;
import pl.es8it.mas.contract.vehicle.dto.IgnitionStatusDTO;
import pl.es8it.mas.contract.vehicle.dto.VehicleErrorResponseDTO;
import pl.es8it.mas.contract.vehicle.dto.VehicleIgnitionResponseDTO;

import static pl.es8it.mas.autotests.common.config.TechnicalConfiguration.Property.ENDPOINTS_RESPONSE_TIMEOUT;
import static pl.es8it.mas.autotests.common.config.TechnicalConfiguration.getDurationInMillis;

public class VehicleSteps {

    private static final int TIMEOUT_EXCEEDING_FACTOR = 2;
    private static final String VEHICLE_INTERNAL_ERROR_CODE = "VEHERR-0001T";
    private static final String VEHICLE_INTERNAL_ERROR_MESSAGE = "Vehicle software error";

    private final VehicleSimulator vehicleSimulator;

    public VehicleSteps(VehicleSimulator vehicleSimulator) {
        this.vehicleSimulator = vehicleSimulator;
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
    }

    @Given("the vehicle reports an internal error")
    public void theVehicleReportsAnInternalError() {
        var error = new VehicleErrorResponseDTO();
        error.setErrorCode(VEHICLE_INTERNAL_ERROR_CODE);
        error.setErrorMessage(VEHICLE_INTERNAL_ERROR_MESSAGE);
        vehicleSimulator.reportError(error);
    }

    @Given("the vehicle takes too long to respond")
    public void theVehicleTakesTooLongToRespond() {
        var ignition = new VehicleIgnitionResponseDTO();
        ignition.setStatus(IgnitionStatusDTO.ON);
        var delay = getDurationInMillis(ENDPOINTS_RESPONSE_TIMEOUT).multipliedBy(TIMEOUT_EXCEEDING_FACTOR);
        vehicleSimulator.reportIgnitionWithDelay(delay, ignition);
    }

    @Given("the vehicle reports an invalid data error")
    public void theVehicleReportsAnInvalidDataError() {
        vehicleSimulator.reportIgnition(new VehicleIgnitionResponseDTO());
    }
}
