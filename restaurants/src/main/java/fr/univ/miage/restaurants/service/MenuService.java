package fr.univ.miage.restaurants.service;

import fr.univ.miage.restaurants.dto.MenuDTO;
import fr.univ.miage.restaurants.entity.Menu;
import fr.univ.miage.restaurants.repository.MenuRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {

    private final RabbitTemplate rabbitTemplate;
    private final MenuRepository menuRepository;

    public MenuService(RabbitTemplate rabbitTemplate, MenuRepository menuRepository) {
        this.rabbitTemplate = rabbitTemplate;
        this.menuRepository = menuRepository;
    }

    public List<Menu> getMenus(String restaurant) {
        return menuRepository.findByRestaurant(restaurant);
    }

    public Menu creerMenu(MenuDTO menuDTO, String userNameRestaurant) {
        if (menuRepository.existsByNomAndRestaurant(menuDTO.nom, userNameRestaurant)) {
            throw new IllegalArgumentException("Un menu avec ce nom existe déjà.");
        }

        Menu nouveauMenu = new Menu(menuDTO.nom, menuDTO.composants, menuDTO.prix, userNameRestaurant);
        menuRepository.save(nouveauMenu);

        try {
            rabbitTemplate.convertAndSend("commande.exchange", "menu_routing", nouveauMenu);
        } catch (Exception e) {
            throw new IllegalArgumentException("Problème lié à RabbitMQ.");
        }

        return nouveauMenu;
    }
}
