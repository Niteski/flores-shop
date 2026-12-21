package de.flores.shop;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ShopController {

    private final WelcomeService welcomeService;

    public ShopController(WelcomeService welcomeService) {
        this.welcomeService = welcomeService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", welcomeService.getWelcomeMessage());
        return "index";
    }
}

