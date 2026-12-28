package pl.es8it.mas.autotests.diagnostics.hooks;

import io.cucumber.java.After;
import io.cucumber.java.BeforeAll;
import pl.es8it.mas.autotests.diagnostics.client.VehicleSimulatorClient;

import static pl.es8it.mas.autotests.common.hooks.Readiness.waitUntilReady;

public class VehicleSimulatorHooks {

    private final VehicleSimulatorClient vehicleSimulator;

    public VehicleSimulatorHooks(VehicleSimulatorClient vehicleSimulator) {
        this.vehicleSimulator = vehicleSimulator;
    }

    @BeforeAll
    public static void waitForVehicleSimulator() {
        waitUntilReady(new VehicleSimulatorClient());
    }

    @After
    public void resetVehicle() {
        vehicleSimulator.reset();
    }
}
