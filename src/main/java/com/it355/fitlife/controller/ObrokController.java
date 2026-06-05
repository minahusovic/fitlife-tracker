package com.it355.fitlife.controller;

import com.it355.fitlife.model.Obrok;
import com.it355.fitlife.service.FitLifeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ObrokController {

    private final FitLifeService fitLifeService;

    public ObrokController(FitLifeService fitLifeService) {
        this.fitLifeService = fitLifeService;
    }

    @GetMapping("/obroci")
    public String prikaziObroke(Model model) {
        model.addAttribute("obroci", fitLifeService.getObroci());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        model.addAttribute("fitLifeService", fitLifeService);
        return "obroci";
    }

    @GetMapping("/obroci/dodaj")
    public String prikaziFormuZaDodavanje(Model model) {
        model.addAttribute("obrok", new Obrok());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        return "obrok-forma";
    }

    @PostMapping("/obroci/sacuvaj")
    public String sacuvajObrok(@ModelAttribute Obrok obrok) {
        fitLifeService.saveObrok(obrok);
        return "redirect:/obroci";
    }

    @GetMapping("/obroci/izmeni/{id}")
    public String prikaziFormuZaIzmenu(@PathVariable Long id, Model model) {
        Obrok obrok = fitLifeService.findObrokById(id);
        model.addAttribute("obrok", obrok);
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        return "obrok-forma";
    }

    @GetMapping("/obroci/obrisi/{id}")
    public String obrisiObrok(@PathVariable Long id) {
        fitLifeService.deleteObrok(id);
        return "redirect:/obroci";
    }
}