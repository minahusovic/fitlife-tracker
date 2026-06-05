package com.it355.fitlife.controller;

import com.it355.fitlife.service.FitLifeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final FitLifeService fitLifeService;

    public HomeController(FitLifeService fitLifeService) {
        this.fitLifeService = fitLifeService;
    }

    @GetMapping("/")
    public String pocetna(Model model) {
        model.addAttribute("brojKorisnika", fitLifeService.getKorisnici().size());
        model.addAttribute("brojNamirnica", fitLifeService.getNamirnice().size());
        model.addAttribute("brojObroka", fitLifeService.getObroci().size());
        model.addAttribute("brojStavkiObroka", fitLifeService.getStavkeObroka().size());
        model.addAttribute("brojVezbi", fitLifeService.getVezbe().size());
        model.addAttribute("brojTreninga", fitLifeService.getTreninzi().size());
        model.addAttribute("brojStavkiTreninga", fitLifeService.getStavkeTreninga().size());
        model.addAttribute("brojNapredaka", fitLifeService.getNapredakLista().size());

        return "index";
    }
}