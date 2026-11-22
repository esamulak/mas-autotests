package pl.es8it.mas.autotests.diagnostics.hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import pl.es8it.mas.autotests.diagnostics.client.VehicleSimulator;

public class VehicleSimulatorHooks {

    private final VehicleSimulator vehicleSimulator;

    public VehicleSimulatorHooks(VehicleSimulator vehicleSimulator) {
        this.vehicleSimulator = vehicleSimulator;
    }

    @BeforeAll
    public static void connectToMessageBroker() {
        VehicleSimulator.connect();
    }

    @After
    public void disconnectVehicle() {
        vehicleSimulator.disconnect();
    }

    @AfterAll
    public static void disconnectFromMessageBroker() {
        VehicleSimulator.close();
    }
}
