package com.it355.fitlife.controller;

import com.it355.fitlife.model.StavkaTreninga;
import com.it355.fitlife.service.FitLifeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StavkaTreningaController {

    private final FitLifeService fitLifeService;

    public StavkaTreningaController(FitLifeService fitLifeService) {
        this.fitLifeService = fitLifeService;
    }

    @GetMapping("/stavke-treninga")
    public String prikaziStavkeTreninga(Model model) {
        model.addAttribute("stavkeTreninga", fitLifeService.getStavkeTreninga());
        model.addAttribute("treninzi", fitLifeService.getTreninzi());
        model.addAttribute("vezbe", fitLifeService.getVezbe());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        model.addAttribute("fitLifeService", fitLifeService);
        return "stavke-treninga";
    }

    @GetMapping("/stavke-treninga/dodaj")
    public String prikaziFormuZaDodavanje(Model model) {
        model.addAttribute("stavkaTreninga", new StavkaTreninga());
        model.addAttribute("treninzi", fitLifeService.getTreninzi());
        model.addAttribute("vezbe", fitLifeService.getVezbe());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        model.addAttribute("fitLifeService", fitLifeService);
        return "stavka-treninga-forma";
    }

    @PostMapping("/stavke-treninga/sacuvaj")
    public String sacuvajStavkuTreninga(@ModelAttribute StavkaTreninga stavkaTreninga) {
        fitLifeService.saveStavkaTreninga(stavkaTreninga);
        return "redirect:/stavke-treninga";
    }

    @GetMapping("/stavke-treninga/izmeni/{id}")
    public String prikaziFormuZaIzmenu(@PathVariable Long id, Model model) {
        StavkaTreninga stavkaTreninga = fitLifeService.findStavkaTreningaById(id);
        model.addAttribute("stavkaTreninga", stavkaTreninga);
        model.addAttribute("treninzi", fitLifeService.getTreninzi());
        model.addAttribute("vezbe", fitLifeService.getVezbe());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        model.addAttribute("fitLifeService", fitLifeService);
        return "stavka-treninga-forma";
    }

    @GetMapping("/stavke-treninga/obrisi/{id}")
    public String obrisiStavkuTreninga(@PathVariable Long id) {
        fitLifeService.deleteStavkaTreninga(id);
        return "redirect:/stavke-treninga";
    }
}