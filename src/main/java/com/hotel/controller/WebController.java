package com.hotel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WebController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("currentPage", "dashboard");
        return "pages/index";
    }

    @GetMapping("/clients")
    public String clients(Model model) {
        model.addAttribute("currentPage", "clients");
        return "pages/clients";
    }

    @GetMapping("/chambres")
    public String chambres(Model model) {
        model.addAttribute("currentPage", "chambres");
        return "pages/chambres";
    }

    @GetMapping("/reservations")
    public String reservations(Model model) {
        model.addAttribute("currentPage", "reservations");
        return "pages/reservations";
    }

    @GetMapping("/reserver")
    public String reserver(
            @RequestParam(required = false) Long clientId,
            @RequestParam(required = false) Long chambreId,
            Model model) {
        model.addAttribute("currentPage", "reserver");
        if (clientId != null)  model.addAttribute("clientId",  clientId);
        if (chambreId != null) model.addAttribute("chambreId", chambreId);
        return "pages/reserver";
    }
}