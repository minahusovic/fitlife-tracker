package com.it355.fitlife.controller;

import com.it355.fitlife.model.Napredak;
import com.it355.fitlife.service.FitLifeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class NapredakController {

    private final FitLifeService fitLifeService;

    public NapredakController(FitLifeService fitLifeService) {
        this.fitLifeService = fitLifeService;
    }

    @GetMapping("/napredak")
    public String prikaziNapredak(Model model) {
        model.addAttribute("napredakLista", fitLifeService.getNapredakLista());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        model.addAttribute("fitLifeService", fitLifeService);
        return "napredak";
    }

    @GetMapping("/napredak/dodaj")
    public String prikaziFormuZaDodavanje(Model model) {
        model.addAttribute("napredak", new Napredak());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        return "napredak-forma";
    }

    @PostMapping("/napredak/sacuvaj")
    public String sacuvajNapredak(@ModelAttribute Napredak napredak) {
        fitLifeService.saveNapredak(napredak);
        return "redirect:/napredak";
    }

    @GetMapping("/napredak/izmeni/{id}")
    public String prikaziFormuZaIzmenu(@PathVariable Long id, Model model) {
        Napredak napredak = fitLifeService.findNapredakById(id);
        model.addAttribute("napredak", napredak);
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        return "napredak-forma";
    }

    @GetMapping("/napredak/obrisi/{id}")
    public String obrisiNapredak(@PathVariable Long id) {
        fitLifeService.deleteNapredak(id);
        return "redirect:/napredak";
    }
}