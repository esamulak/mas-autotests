package pl.es8it.mas.autotests.diagnostics.steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import pl.es8it.mas.autotests.diagnostics.client.VehicleSimulator;
import pl.es8it.mas.contract.vehicle.VehicleMessageTypes;
import pl.es8it.mas.contract.vehicle.dto.IgnitionStatusDTO;
import pl.es8it.mas.contract.vehicle.dto.VehicleIgnitionDTO;

import static pl.es8it.mas.autotests.common.mapper.JsonMapper.toJson;

public class VehicleSteps {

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
        throw new PendingException("Pending implementation");
    }

    @Given("the vehicle reports an internal error")
    public void theVehicleReportsAnInternalError() {
        throw new PendingException("Pending implementation");
    }

    @Given("the vehicle takes too long to respond")
    public void theVehicleTakesTooLongToRespond() {
        throw new PendingException("Pending implementation");
    }

    @Given("the vehicle reports an invalid data error")
    public void theVehicleReportsAnInvalidDataError() {
        throw new PendingException("Pending implementation");
    }
}
