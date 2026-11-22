package pl.es8it.mas.autotests.diagnostics.client;

import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.concurrent.TimeoutException;

import static java.nio.charset.StandardCharsets.UTF_8;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.Variable.RABBITMQ_HOST;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.Variable.RABBITMQ_PASSWORD;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.Variable.RABBITMQ_PORT;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.Variable.RABBITMQ_USERNAME;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.getInt;
import static pl.es8it.mas.autotests.common.config.EnvironmentConfiguration.getString;
import static pl.es8it.mas.contract.vehicle.VehicleTopics.EXCHANGE;
import static pl.es8it.mas.contract.vehicle.VehicleTopics.IGNITION_REQUEST;
import static pl.es8it.mas.contract.vehicle.VehicleTopics.IGNITION_RESPONSE;

public class VehicleSimulator {

    private static Connection connection;

    private Channel channel;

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

    public void respondToIgnitionRequests(String type, String body) {
        respondToIgnitionRequestsWithDelay(Duration.ZERO, type, body);
    }

    public void respondToIgnitionRequestsWithDelay(Duration delay, String type, String body) {
        var properties = new AMQP.BasicProperties.Builder()
                .type(type)
                .build();
        try {
            channel = connection.createChannel();
            var queue = channel.queueDeclare().getQueue();
            channel.queueBind(queue, EXCHANGE, IGNITION_REQUEST);
            channel.basicConsume(queue, true, (consumerTag, request) -> {
                sleep(delay);
                channel.basicPublish(EXCHANGE, IGNITION_RESPONSE, properties, body.getBytes(UTF_8));
            }, consumerTag -> {
            });
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void disconnect() {
        if (channel == null) {
            return;
        }
        try {
            channel.close();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (TimeoutException e) {
            throw new IllegalStateException(e);
        } finally {
            channel = null;
        }
    }

    private static void sleep(Duration delay) {
        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }
}
