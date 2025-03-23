package fr.univ.miage.restaurants.controller;

import fr.univ.miage.restaurants.dto.MenuDTO;
import fr.univ.miage.restaurants.entity.Menu;
import fr.univ.miage.restaurants.service.MenuService;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;



import java.util.List;

@RestController
@RequestMapping("/menus")
public class MenuController {
    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @PostMapping(produces = "application/json", consumes = "application/json")
    public Menu creerMenu(@RequestBody MenuDTO menuDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userNameRestaurant = authentication.getName();  // 🔥 Récupération du username
        return menuService.creerMenu(menuDTO, userNameRestaurant);
    }

    @GetMapping(produces = "application/json")
    public List<Menu> getMenus() {
        return menuService.getMenus();
    }
}