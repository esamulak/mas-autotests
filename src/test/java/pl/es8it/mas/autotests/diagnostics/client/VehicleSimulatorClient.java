package pl.es8it.mas.autotests.diagnostics.client;

import io.restassured.http.ContentType;
import pl.es8it.mas.autotests.common.client.AbstractClient;
import pl.es8it.mas.contract.vehicle.dto.VehicleErrorResponseDTO;
import pl.es8it.mas.contract.vehicle.dto.VehicleIgnitionResponseDTO;

import java.time.Duration;
import java.util.Map;

import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.Variable.VEHICLE_SIMULATOR_URL;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.getString;
import static pl.es8it.mas.autotests.common.mapper.JsonMapper.toJson;
import static pl.es8it.mas.contract.vehicle.VehicleTopics.IGNITION_ERROR;
import static pl.es8it.mas.contract.vehicle.VehicleTopics.IGNITION_REQUEST;
import static pl.es8it.mas.contract.vehicle.VehicleTopics.IGNITION_RESPONSE;

public class VehicleSimulatorClient extends AbstractClient {

    private static final String PATH_STUBS = "/stubs";
    private static final String PATH_STUBS_RESET = "/stubs/reset";
    private static final int NO_CONTENT = 204;

    public VehicleSimulatorClient() {
        super("Vehicle simulator", getString(VEHICLE_SIMULATOR_URL));
    }

    public void reportIgnition(VehicleIgnitionResponseDTO ignition) {
        reportIgnitionWithDelay(Duration.ZERO, ignition);
    }

    public void reportIgnitionWithDelay(Duration delay, VehicleIgnitionResponseDTO ignition) {
        setResponse(IGNITION_RESPONSE, ignition, delay);
    }

    public void reportError(VehicleErrorResponseDTO error) {
        setResponse(IGNITION_ERROR, error, Duration.ZERO);
    }

    public void disconnect() {
        request().queryParam("request", toTopic(IGNITION_REQUEST)).delete(PATH_STUBS).then().statusCode(NO_CONTENT);
    }

    public void reset() {
        request().post(PATH_STUBS_RESET).then().statusCode(NO_CONTENT);
    }

    private void setResponse(String response, Object body, Duration delay) {
        var stub = Map.of(
                "request", toTopic(IGNITION_REQUEST),
                "response", toTopic(response),
                "body", toJson(body),
                "delay", delay.toString());
        request().contentType(ContentType.JSON).body(stub).put(PATH_STUBS).then().statusCode(NO_CONTENT);
    }

    private static String toTopic(String routingKey) {
        return routingKey.replace('.', '/');
    }
}
