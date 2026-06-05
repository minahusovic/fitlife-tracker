package com.it355.fitlife.controller;

import com.it355.fitlife.model.Trening;
import com.it355.fitlife.service.FitLifeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TreningController {

    private final FitLifeService fitLifeService;

    public TreningController(FitLifeService fitLifeService) {
        this.fitLifeService = fitLifeService;
    }

    @GetMapping("/treninzi")
    public String prikaziTreninge(Model model) {
        model.addAttribute("treninzi", fitLifeService.getTreninzi());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        model.addAttribute("fitLifeService", fitLifeService);
        return "treninzi";
    }

    @GetMapping("/treninzi/dodaj")
    public String prikaziFormuZaDodavanje(Model model) {
        model.addAttribute("trening", new Trening());
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        return "trening-forma";
    }

    @PostMapping("/treninzi/sacuvaj")
    public String sacuvajTrening(@ModelAttribute Trening trening) {
        fitLifeService.saveTrening(trening);
        return "redirect:/treninzi";
    }

    @GetMapping("/treninzi/izmeni/{id}")
    public String prikaziFormuZaIzmenu(@PathVariable Long id, Model model) {
        Trening trening = fitLifeService.findTreningById(id);
        model.addAttribute("trening", trening);
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        return "trening-forma";
    }

    @GetMapping("/treninzi/obrisi/{id}")
    public String obrisiTrening(@PathVariable Long id) {
        fitLifeService.deleteTrening(id);
        return "redirect:/treninzi";
    }
}