package com.restaurantservice.controller;

import com.restaurantservice.security.SecurityUtils;
import com.restaurantservice.dto.MenuDTO;
import com.restaurantservice.entity.Menu;
import com.restaurantservice.service.MenuService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurant/menus")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @PostMapping(produces = "application/json", consumes = "application/json")
    public Menu creerMenu(@RequestBody MenuDTO menuDTO) {
        String userNameRestaurant = SecurityUtils.getCurrentUsername();
        return menuService.creerMenu(menuDTO, userNameRestaurant);
    }

    @GetMapping(produces = "application/json")
    public List<Menu> getMenus() {
        String username = SecurityUtils.getCurrentUsername();
        return menuService.getMenus(username);
    }
}
