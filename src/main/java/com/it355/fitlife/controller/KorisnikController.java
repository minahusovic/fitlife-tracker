package com.it355.fitlife.controller;

import com.it355.fitlife.model.Korisnik;
import com.it355.fitlife.service.FitLifeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class KorisnikController {

    private final FitLifeService fitLifeService;

    public KorisnikController(FitLifeService fitLifeService) {
        this.fitLifeService = fitLifeService;
    }

    @GetMapping("/korisnici")
    public String prikaziKorisnike(Model model) {
        model.addAttribute("korisnici", fitLifeService.getKorisnici());
        return "korisnici";
    }

    @GetMapping("/korisnici/dodaj")
    public String prikaziFormuZaDodavanje(Model model) {
        model.addAttribute("korisnik", new Korisnik());
        return "korisnik-forma";
    }

    @PostMapping("/korisnici/sacuvaj")
    public String sacuvajKorisnika(@ModelAttribute Korisnik korisnik) {
        fitLifeService.saveKorisnik(korisnik);
        return "redirect:/korisnici";
    }

    @GetMapping("/korisnici/izmeni/{id}")
    public String prikaziFormuZaIzmenu(@PathVariable Long id, Model model) {
        Korisnik korisnik = fitLifeService.findKorisnikById(id);
        model.addAttribute("korisnik", korisnik);
        return "korisnik-forma";
    }

    @GetMapping("/korisnici/obrisi/{id}")
    public String obrisiKorisnika(@PathVariable Long id) {
        fitLifeService.deleteKorisnik(id);
        return "redirect:/korisnici";
    }
}