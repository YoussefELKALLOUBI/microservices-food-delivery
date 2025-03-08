package fr.univ.miage.restaurants.rabbitMQ;

import fr.univ.miage.restaurants.dto.MenuDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class MenuConsumer {

    @RabbitListener(queues = "menu_queue")
    public void recevoirMessage(MenuDTO menuDTO) {
        System.out.println("(Client) Nouveau menu créé : " + menuDTO.toString());
    }
}

