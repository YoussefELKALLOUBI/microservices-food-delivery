package com.livraisonservice.rabbitmq;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

;
@Configuration
public class RabbitMQConfig {


        @Bean
        public DirectExchange exchange() {
            return new DirectExchange("commande.exchange");
        }

        @Bean
        public Queue livraisonQueue() {
            return new Queue("livraison_queue");
        }

        @Bean
        public Binding livraisonBinding(Queue livraisonQueue, DirectExchange exchange) {
            return BindingBuilder.bind(livraisonQueue).to(exchange).with("livraison_routing");
        }

        @Bean
        public Jackson2JsonMessageConverter messageConverter() {
            return new Jackson2JsonMessageConverter();
        }

        // to Client commande arrivée
        @Bean
        public Queue commandeArriveeQueue() {
            return new Queue("arrivee_queue");
        }

        @Bean
        public Binding commandeArriveeBinding(Queue commandeArriveeQueue, DirectExchange exchange) {
            return BindingBuilder.bind(commandeArriveeQueue).to(exchange).with("arrivee_routing");
        }

        // to Livraison commencée
        @Bean
        public Queue livraisonCommenceeQueue() {
            return new Queue("livraison_commencee_queue");
        }

        @Bean
        public Binding livraisonCommenceeBinding(Queue livraisonCommenceeQueue, DirectExchange exchange) {
            return BindingBuilder.bind(livraisonCommenceeQueue).to(exchange).with("livraison_commencee_routing");
        }
    }




