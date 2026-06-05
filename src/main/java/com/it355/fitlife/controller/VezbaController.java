package com.it355.fitlife.controller;

import com.it355.fitlife.model.Vezba;
import com.it355.fitlife.service.FitLifeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class VezbaController {

    private final FitLifeService fitLifeService;

    public VezbaController(FitLifeService fitLifeService) {
        this.fitLifeService = fitLifeService;
    }

    @GetMapping("/vezbe")
    public String prikaziVezbe(Model model) {
        model.addAttribute("vezbe", fitLifeService.getVezbe());
        return "vezbe";
    }

    @GetMapping("/vezbe/dodaj")
    public String prikaziFormuZaDodavanje(Model model) {
        model.addAttribute("vezba", new Vezba());
        return "vezba-forma";
    }

    @PostMapping("/vezbe/sacuvaj")
    public String sacuvajVezbu(@ModelAttribute Vezba vezba) {
        fitLifeService.saveVezba(vezba);
        return "redirect:/vezbe";
    }

    @GetMapping("/vezbe/izmeni/{id}")
    public String prikaziFormuZaIzmenu(@PathVariable Long id, Model model) {
        Vezba vezba = fitLifeService.findVezbaById(id);
        model.addAttribute("vezba", vezba);
        return "vezba-forma";
    }

    @GetMapping("/vezbe/obrisi/{id}")
    public String obrisiVezbu(@PathVariable Long id) {
        fitLifeService.deleteVezba(id);
        return "redirect:/vezbe";
    }
}