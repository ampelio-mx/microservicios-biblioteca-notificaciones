package com.bibliotecanotificacionms.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ServiceRabbitConsumer {

    @RabbitListener(queues = "order-queue")
    public void receiveOrder(String message) {
        System.out.println("📥 Mensaje recibido: " + message);
    }
}
