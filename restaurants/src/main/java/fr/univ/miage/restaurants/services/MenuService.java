package fr.univ.miage.restaurants.services;

import fr.univ.miage.restaurants.dto.MenuDTO;
import fr.univ.miage.restaurants.entities.Menu;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MenuService {

    private final RabbitTemplate rabbitTemplate;

    public MenuService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    private List<Menu> menus = new ArrayList<>();

    public Menu creerMenu(MenuDTO menuDTO, String userNameRestaurant) {

        // Vérifier si le nom du menu est déjà existant
        for (Menu m : menus) {
            if (m.getNom().equalsIgnoreCase(menuDTO.nom) && m.getRestaurant().equalsIgnoreCase(userNameRestaurant)) {
                throw new IllegalArgumentException("Un menu avec ce nom existe déjà.");
            }
        }

        Menu nouveauMenu = new Menu(menuDTO.nom, menuDTO.composants, menuDTO.prix, userNameRestaurant);
        menus.add(nouveauMenu);

        //-------RabbitMQ-------
        try {
            rabbitTemplate.convertAndSend("commande.exchange", "menu_routing", nouveauMenu);
        } catch (Exception e) {
            throw new IllegalArgumentException("Problème lié à rabbitmq");
        }
        //----------------------

        return nouveauMenu;
    }

    public List<Menu> getMenus() {
        return menus;
    }
}

