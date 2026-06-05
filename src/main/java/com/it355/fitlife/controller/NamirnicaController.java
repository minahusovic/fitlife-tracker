package com.it355.fitlife.controller;

import com.it355.fitlife.model.Namirnica;
import com.it355.fitlife.service.FitLifeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class NamirnicaController {

    private final FitLifeService fitLifeService;

    public NamirnicaController(FitLifeService fitLifeService) {
        this.fitLifeService = fitLifeService;
    }

    @GetMapping("/namirnice")
    public String prikaziNamirnice(Model model) {
        model.addAttribute("namirnice", fitLifeService.getNamirnice());
        return "namirnice";
    }

    @GetMapping("/namirnice/dodaj")
    public String prikaziFormuZaDodavanje(Model model) {
        model.addAttribute("namirnica", new Namirnica());
        return "namirnica-forma";
    }

    @PostMapping("/namirnice/sacuvaj")
    public String sacuvajNamirnicu(@ModelAttribute Namirnica namirnica) {
        fitLifeService.saveNamirnica(namirnica);
        return "redirect:/namirnice";
    }

    @GetMapping("/namirnice/izmeni/{id}")
    public String prikaziFormuZaIzmenu(@PathVariable Long id, Model model) {
        Namirnica namirnica = fitLifeService.findNamirnicaById(id);
        model.addAttribute("namirnica", namirnica);
        return "namirnica-forma";
    }

    @GetMapping("/namirnice/obrisi/{id}")
    public String obrisiNamirnicu(@PathVariable Long id) {
        fitLifeService.deleteNamirnica(id);
        return "redirect:/namirnice";
    }
}