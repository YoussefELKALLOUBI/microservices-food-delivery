package com.clientservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public DirectExchange exchange() {
        return new DirectExchange("client.exchange");
    }

    @Bean
    public Queue preparationQueue() {
        return new Queue("new_commande_queue");
    }

    @Bean
    public Binding binding(Queue newCommandequeue, DirectExchange exchange) {
        return BindingBuilder.bind(newCommandequeue).to(exchange).with("new_commande_routing");
    }

    // Utiliser JSON pour convertir les objets
    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

}
