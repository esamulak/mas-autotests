package pl.es8it.mas.autotests.diagnostics.steps;

import io.cucumber.java.en.Given;
import pl.es8it.mas.autotests.diagnostics.client.VehicleSimulator;
import pl.es8it.mas.contract.vehicle.VehicleMessageTypes;
import pl.es8it.mas.contract.vehicle.dto.IgnitionStatusDTO;
import pl.es8it.mas.contract.vehicle.dto.VehicleErrorDTO;
import pl.es8it.mas.contract.vehicle.dto.VehicleIgnitionDTO;

import static pl.es8it.mas.autotests.common.config.TechnicalConfiguration.Property.ENDPOINTS_RESPONSE_TIMEOUT;
import static pl.es8it.mas.autotests.common.config.TechnicalConfiguration.getDurationInMillis;
import static pl.es8it.mas.autotests.common.mapper.JsonMapper.toJson;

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
        var ignition = new VehicleIgnitionDTO();
        ignition.setStatus(status);
        vehicleSimulator.respondToIgnitionRequests(VehicleMessageTypes.IGNITION, toJson(ignition));
    }

    @Given("the vehicle is not connected")
    public void theVehicleIsNotConnected() {
        vehicleSimulator.disconnect();
    }

    @Given("the vehicle reports an internal error")
    public void theVehicleReportsAnInternalError() {
        var error = new VehicleErrorDTO();
        error.setErrorCode(VEHICLE_INTERNAL_ERROR_CODE);
        error.setErrorMessage(VEHICLE_INTERNAL_ERROR_MESSAGE);
        vehicleSimulator.respondToIgnitionRequests(VehicleMessageTypes.ERROR, toJson(error));
    }

    @Given("the vehicle takes too long to respond")
    public void theVehicleTakesTooLongToRespond() {
        var ignition = new VehicleIgnitionDTO();
        ignition.setStatus(IgnitionStatusDTO.ON);
        var delay = getDurationInMillis(ENDPOINTS_RESPONSE_TIMEOUT).multipliedBy(TIMEOUT_EXCEEDING_FACTOR);
        vehicleSimulator.respondToIgnitionRequestsWithDelay(delay, VehicleMessageTypes.IGNITION, toJson(ignition));
    }

    @Given("the vehicle reports an invalid data error")
    public void theVehicleReportsAnInvalidDataError() {
        vehicleSimulator.respondToIgnitionRequests(VehicleMessageTypes.IGNITION, toJson(new VehicleIgnitionDTO()));
    }
}
