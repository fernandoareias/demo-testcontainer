package com.integratedtests.demo;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.testcontainers.containers.RabbitMQContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.io.IOException;
import java.net.URISyntaxException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeoutException;

@Testcontainers
public class DemoTest {

    @Container
    private static final RabbitMQContainer rabbitMQ = new RabbitMQContainer("rabbitmq:3-management")
            .withExchange("fee-exchange", "direct")
            .withQueue("fee-cnp-queue")
            .withBinding("fee-exchange", "fee-cnp-queue", "fee-cnp");

    private Connection connection;
    private Channel channel;

    @BeforeEach
    void setUp() throws IOException, TimeoutException, URISyntaxException, NoSuchAlgorithmException, KeyManagementException {
        ConnectionFactory factory = new ConnectionFactory();
        // Usa AMQP sem TLS; o container não está configurado para AMQPS
        factory.setUri(rabbitMQ.getAmqpUrl());
        connection = factory.newConnection();
        channel = connection.createChannel();
    }

    @AfterEach
    void tearDown() throws IOException, TimeoutException {
        if (channel != null && channel.isOpen()) {
            channel.close();
        }
        if (connection != null && connection.isOpen()) {
            connection.close();
        }
    }

    @Test
    void simpleTest() {
        Assertions.assertEquals(1, 1);
    }
}
