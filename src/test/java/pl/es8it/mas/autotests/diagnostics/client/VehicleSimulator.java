package pl.es8it.mas.autotests.diagnostics.client;

import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.concurrent.TimeoutException;

import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.Variable.RABBITMQ_HOST;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.Variable.RABBITMQ_PASSWORD;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.Variable.RABBITMQ_PORT;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.Variable.RABBITMQ_USERNAME;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.getInt;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.getString;

public class VehicleSimulator {

    private static Connection connection;

    public static void connect() {
        var factory = new ConnectionFactory();
        factory.setHost(getString(RABBITMQ_HOST));
        factory.setPort(getInt(RABBITMQ_PORT));
        factory.setUsername(getString(RABBITMQ_USERNAME));
        factory.setPassword(getString(RABBITMQ_PASSWORD));
        try {
            connection = factory.newConnection();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (TimeoutException e) {
            throw new IllegalStateException(e);
        }
    }

    public static void close() {
        try {
            connection.close();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
