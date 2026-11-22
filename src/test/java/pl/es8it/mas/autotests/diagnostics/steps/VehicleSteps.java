package pl.es8it.mas.autotests.diagnostics.steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import pl.es8it.mas.contract.vehicle.dto.IgnitionStatusDTO;

public class VehicleSteps {

    @Given("the vehicle reports the ignition {}")
    public void theVehicleReportsTheIgnition(IgnitionStatusDTO status) {
        throw new PendingException("Pending implementation");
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
