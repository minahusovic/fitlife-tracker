package com.it355.fitlife.controller;

import com.it355.fitlife.model.StavkaObroka;
import com.it355.fitlife.service.FitLifeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StavkaObrokaController {

    private final FitLifeService fitLifeService;

    public StavkaObrokaController(FitLifeService fitLifeService) {
        this.fitLifeService = fitLifeService;
    }

    @GetMapping("/stavke-obroka")
    public String prikaziStavkeObroka(Model model) {
        model.addAttribute("stavkeObroka", fitLifeService.getStavkeObroka());
        model.addAttribute("obroci", fitLifeService.getObroci());
        model.addAttribute("namirnice", fitLifeService.getNamirnice());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        model.addAttribute("fitLifeService", fitLifeService);
        return "stavke-obroka";
    }

    @GetMapping("/stavke-obroka/dodaj")
    public String prikaziFormuZaDodavanje(Model model) {
        model.addAttribute("stavkaObroka", new StavkaObroka());
        model.addAttribute("obroci", fitLifeService.getObroci());
        model.addAttribute("namirnice", fitLifeService.getNamirnice());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        model.addAttribute("fitLifeService", fitLifeService);
        return "stavka-obroka-forma";
    }

    @PostMapping("/stavke-obroka/sacuvaj")
    public String sacuvajStavkuObroka(@ModelAttribute StavkaObroka stavkaObroka) {
        fitLifeService.saveStavkaObroka(stavkaObroka);
        return "redirect:/stavke-obroka";
    }

    @GetMapping("/stavke-obroka/izmeni/{id}")
    public String prikaziFormuZaIzmenu(@PathVariable Long id, Model model) {
        StavkaObroka stavkaObroka = fitLifeService.findStavkaObrokaById(id);
        model.addAttribute("stavkaObroka", stavkaObroka);
        model.addAttribute("obroci", fitLifeService.getObroci());
        model.addAttribute("namirnice", fitLifeService.getNamirnice());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        model.addAttribute("fitLifeService", fitLifeService);
        return "stavka-obroka-forma";
    }

    @GetMapping("/stavke-obroka/obrisi/{id}")
    public String obrisiStavkuObroka(@PathVariable Long id) {
        fitLifeService.deleteStavkaObroka(id);
        return "redirect:/stavke-obroka";
    }
}