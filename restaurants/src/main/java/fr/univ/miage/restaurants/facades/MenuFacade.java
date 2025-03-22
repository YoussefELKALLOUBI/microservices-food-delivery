package fr.univ.miage.restaurants.facades;

import fr.univ.miage.restaurants.dto.MenuDTO;
import fr.univ.miage.restaurants.entities.Menu;
import fr.univ.miage.restaurants.services.MenuService;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;



import java.util.List;

@RestController
@RequestMapping("/menus")
public class MenuFacade {
    private final MenuService menuService;

    public MenuFacade(MenuService menuService) {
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