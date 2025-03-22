package fr.univ.miage.restaurants.rabbitMQ;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public DirectExchange exchange() {
        return new DirectExchange("commande.exchange");
    }

    @Bean
    public Queue preparationQueue() {
        return new Queue("preparation_queue");
    }

    @Bean
    public Binding binding(Queue preparationQueue, DirectExchange exchange) {
        return BindingBuilder.bind(preparationQueue).to(exchange).with("preparation_routing");
    }

    // Utiliser JSON pour convertir les objets
    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    // Livraison

    @Bean
    public Queue livraisonQueue() {
        return new Queue("livraison_queue");
    }

    @Bean
    public Binding livraisonBinding(Queue livraisonQueue, DirectExchange exchange) {
        return BindingBuilder.bind(livraisonQueue).to(exchange).with("livraison_routing");
    }

    // Menu

    @Bean
    public Queue menuQueue() {
        return new Queue("menu_queue");
    }

    @Bean
    public Binding menuBinding(Queue menuQueue, DirectExchange exchange) {
        return BindingBuilder.bind(menuQueue).to(exchange).with("menu_routing");
    }

    // Preparation

    @Bean
    public Queue newCommandeQueue() {
        return new Queue("new_commande_queue");
    }

    @Bean
    public Binding newCommandeBinding(Queue newCommandeQueue, DirectExchange exchange) {
        return BindingBuilder.bind(newCommandeQueue).to(exchange).with("new_command_routing");
    }

}
