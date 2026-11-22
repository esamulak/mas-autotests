package pl.es8it.mas.autotests.diagnostics.hooks;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import pl.es8it.mas.autotests.diagnostics.client.VehicleSimulator;

public class VehicleSimulatorHooks {

    @BeforeAll
    public static void connectToMessageBroker() {
        VehicleSimulator.connect();
    }

    @AfterAll
    public static void disconnectFromMessageBroker() {
        VehicleSimulator.close();
    }
}
