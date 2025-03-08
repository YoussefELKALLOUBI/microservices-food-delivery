package fr.univ.miage.restaurants.services;

import fr.univ.miage.restaurants.dto.MenuDTO;
import fr.univ.miage.restaurants.entities.Menu;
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

    public Menu creerMenu(MenuDTO menuDTO) {
        for (Menu m : menus) {
            if (m.getNom().equalsIgnoreCase(menuDTO.nom)) {
                throw new IllegalArgumentException("Un menu avec ce nom existe déjà.");
            }
        }

        Menu menu = new Menu(menuDTO.nom, menuDTO.composants, menuDTO.prix);
        menus.add(menu);


        //-------RabbitMQ-------
        rabbitTemplate.convertAndSend("commande.exchange", "menu_routing", menuDTO);
        //----------------------

        return menu;
    }

    public List<Menu> getMenus() {
        return menus;
    }
}

