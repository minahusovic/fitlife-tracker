package com.it355.fitlife.service;

import com.it355.fitlife.model.Korisnik;
import com.it355.fitlife.model.Namirnica;
import com.it355.fitlife.model.Obrok;
import com.it355.fitlife.model.Vezba;
import com.it355.fitlife.model.Trening;
import com.it355.fitlife.model.StavkaTreninga;
import com.it355.fitlife.model.Napredak;
import com.it355.fitlife.model.StavkaObroka;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FitLifeService {

    private List<Korisnik> korisnici = new ArrayList<>();
    private List<Namirnica> namirnice = new ArrayList<>();
    private List<Obrok> obroci = new ArrayList<>();
    private List<StavkaObroka> stavkeObroka = new ArrayList<>();
    private List<Vezba> vezbe = new ArrayList<>();
    private List<Trening> treninzi = new ArrayList<>();
    private List<StavkaTreninga> stavkeTreninga = new ArrayList<>();
    private List<Napredak> napredakLista = new ArrayList<>();

    public FitLifeService() {
        korisnici.add(new Korisnik(1L, "Mina", "Husovic", 22, 162, 63, "Povecanje misicne mase"));
        korisnici.add(new Korisnik(2L, "Ana", "Petrovic", 24, 168, 58, "Odrzavanje forme"));
        korisnici.add(new Korisnik(3L, "Marko", "Jovanovic", 27, 180, 82, "Mrsavljenje"));

        namirnice.add(new Namirnica(1L, "Pileca prsa", 165, 31, 0, 3.6));
        namirnice.add(new Namirnica(2L, "Pirinc", 130, 2.7, 28, 0.3));
        namirnice.add(new Namirnica(3L, "Jaja", 155, 13, 1.1, 11));
        namirnice.add(new Namirnica(4L, "Grcki jogurt", 90, 10, 4, 2));
        namirnice.add(new Namirnica(5L, "Banana", 89, 1.1, 23, 0.3));

        vezbe.add(new Vezba(1L, "Hip thrust", "Gluteus", "Vezba za jacanje gluteusa.", "Srednji"));
        vezbe.add(new Vezba(2L, "RDL", "Zadnja loza", "Vezba za zadnju lozu i gluteus.", "Srednji"));
        vezbe.add(new Vezba(3L, "Lat pulldown", "Ledja", "Vezba za ledjne misice.", "Pocetni"));
        vezbe.add(new Vezba(4L, "Shoulder press", "Ramena", "Vezba za ramena.", "Srednji"));
        vezbe.add(new Vezba(5L, "Traka za trcanje", "Kardio", "Kardio trening.", "Pocetni"));

        obroci.add(new Obrok(1L, 1L, "Rucak", "2026-06-04", "Obrok posle treninga."));
        obroci.add(new Obrok(2L, 1L, "Dorucak", "2026-06-04", "Lagani dorucak."));
        obroci.add(new Obrok(3L, 2L, "Uzina", "2026-06-04", "Brza uzina."));

        stavkeObroka.add(new StavkaObroka(1L, 1L, 1L, 150));
        stavkeObroka.add(new StavkaObroka(2L, 1L, 2L, 200));
        stavkeObroka.add(new StavkaObroka(3L, 2L, 4L, 200));
        stavkeObroka.add(new StavkaObroka(4L, 3L, 5L, 120));

        treninzi.add(new Trening(1L, 1L, "2026-06-04", "Gluteus", 60, 350, "Fokus na hip thrust i RDL."));
        treninzi.add(new Trening(2L, 2L, "2026-06-03", "Kardio", 40, 300, "Brza setnja i traka."));
        treninzi.add(new Trening(3L, 3L, "2026-06-02", "Ledja", 50, 280, "Lat pulldown i veslanje."));

        stavkeTreninga.add(new StavkaTreninga(1L, 1L, 1L, 4, 10, 80));
        stavkeTreninga.add(new StavkaTreninga(2L, 1L, 2L, 4, 12, 40));
        stavkeTreninga.add(new StavkaTreninga(3L, 3L, 3L, 4, 10, 35));

        napredakLista.add(new Napredak(1L, 1L, "2026-06-04", 63, 70, 98, "Dobar napredak u treningu."));
        napredakLista.add(new Napredak(2L, 2L, "2026-06-04", 58, 66, 92, "Odrzavanje forme."));
        napredakLista.add(new Napredak(3L, 3L, "2026-06-04", 82, 88, 101, "Pocetak programa mrsavljenja."));
    }

        public List<Korisnik> getKorisnici() {
        return korisnici;
    }

    public List<Namirnica> getNamirnice() {
        return namirnice;
    }

    public List<Obrok> getObroci() {
        return obroci;
    }

    public List<StavkaObroka> getStavkeObroka() {
    return stavkeObroka;
    }

    public List<Vezba> getVezbe() {
        return vezbe;
    }

    public List<Trening> getTreninzi() {
        return treninzi;
    }

    public List<StavkaTreninga> getStavkeTreninga() {
        return stavkeTreninga;
    }

    public List<Napredak> getNapredakLista() {
        return napredakLista;
    }
        public Korisnik findKorisnikById(Long id) {
        for (Korisnik korisnik : korisnici) {
            if (korisnik.getId().equals(id)) {
                return korisnik;
            }
        }
        return null;
    }

    public void saveKorisnik(Korisnik korisnik) {
        if (korisnik.getId() == null) {
            Long noviId = korisnici.stream()
                    .mapToLong(Korisnik::getId)
                    .max()
                    .orElse(0) + 1;

            korisnik.setId(noviId);
            korisnici.add(korisnik);
        } else {
            Korisnik postojeciKorisnik = findKorisnikById(korisnik.getId());

            if (postojeciKorisnik != null) {
                postojeciKorisnik.setIme(korisnik.getIme());
                postojeciKorisnik.setPrezime(korisnik.getPrezime());
                postojeciKorisnik.setGodine(korisnik.getGodine());
                postojeciKorisnik.setVisina(korisnik.getVisina());
                postojeciKorisnik.setTezina(korisnik.getTezina());
                postojeciKorisnik.setCilj(korisnik.getCilj());
            }
        }
    }

    public void deleteKorisnik(Long id) {
        korisnici.removeIf(korisnik -> korisnik.getId().equals(id));
    }
        public Namirnica findNamirnicaById(Long id) {
        for (Namirnica namirnica : namirnice) {
            if (namirnica.getId().equals(id)) {
                return namirnica;
            }
        }
        return null;
    }

    public void saveNamirnica(Namirnica namirnica) {
        if (namirnica.getId() == null) {
            Long noviId = namirnice.stream()
                    .mapToLong(Namirnica::getId)
                    .max()
                    .orElse(0) + 1;

            namirnica.setId(noviId);
            namirnice.add(namirnica);
        } else {
            Namirnica postojecaNamirnica = findNamirnicaById(namirnica.getId());

            if (postojecaNamirnica != null) {
                postojecaNamirnica.setNaziv(namirnica.getNaziv());
                postojecaNamirnica.setKalorijeNa100g(namirnica.getKalorijeNa100g());
                postojecaNamirnica.setProteiniNa100g(namirnica.getProteiniNa100g());
                postojecaNamirnica.setUgljeniHidratiNa100g(namirnica.getUgljeniHidratiNa100g());
                postojecaNamirnica.setMastiNa100g(namirnica.getMastiNa100g());
            }
        }
    }

    public void deleteNamirnica(Long id) {
        namirnice.removeIf(namirnica -> namirnica.getId().equals(id));
    }
        public Obrok findObrokById(Long id) {
        for (Obrok obrok : obroci) {
            if (obrok.getId().equals(id)) {
                return obrok;
            }
        }
        return null;
    }

    public void saveObrok(Obrok obrok) {
    if (obrok.getId() == null) {
        Long noviId = obroci.stream()
                .mapToLong(Obrok::getId)
                .max()
                .orElse(0) + 1;

        obrok.setId(noviId);
        obroci.add(obrok);
    } else {
        Obrok postojeciObrok = findObrokById(obrok.getId());

        if (postojeciObrok != null) {
            postojeciObrok.setKorisnikId(obrok.getKorisnikId());
            postojeciObrok.setTipObroka(obrok.getTipObroka());
            postojeciObrok.setDatum(obrok.getDatum());
            postojeciObrok.setNapomena(obrok.getNapomena());
        }
    }
}

    public void deleteObrok(Long id) {
    obroci.removeIf(obrok -> obrok.getId().equals(id));
    stavkeObroka.removeIf(stavka -> stavka.getObrokId().equals(id));
}
public StavkaObroka findStavkaObrokaById(Long id) {
    for (StavkaObroka stavka : stavkeObroka) {
        if (stavka.getId().equals(id)) {
            return stavka;
        }
    }
    return null;
}

public void saveStavkaObroka(StavkaObroka stavkaObroka) {
    if (stavkaObroka.getId() == null) {
        Long noviId = stavkeObroka.stream()
                .mapToLong(StavkaObroka::getId)
                .max()
                .orElse(0) + 1;

        stavkaObroka.setId(noviId);
        stavkeObroka.add(stavkaObroka);
    } else {
        StavkaObroka postojecaStavka = findStavkaObrokaById(stavkaObroka.getId());

        if (postojecaStavka != null) {
            postojecaStavka.setObrokId(stavkaObroka.getObrokId());
            postojecaStavka.setNamirnicaId(stavkaObroka.getNamirnicaId());
            postojecaStavka.setKolicinaGrama(stavkaObroka.getKolicinaGrama());
        }
    }
}

public void deleteStavkaObroka(Long id) {
    stavkeObroka.removeIf(stavka -> stavka.getId().equals(id));
}
public Vezba findVezbaById(Long id) {
    for (Vezba vezba : vezbe) {
        if (vezba.getId().equals(id)) {
            return vezba;
        }
    }
    return null;
}

public void saveVezba(Vezba vezba) {
    if (vezba.getId() == null) {
        Long noviId = vezbe.stream()
                .mapToLong(Vezba::getId)
                .max()
                .orElse(0) + 1;

        vezba.setId(noviId);
        vezbe.add(vezba);
    } else {
        Vezba postojecaVezba = findVezbaById(vezba.getId());

        if (postojecaVezba != null) {
            postojecaVezba.setNaziv(vezba.getNaziv());
            postojecaVezba.setMisicnaGrupa(vezba.getMisicnaGrupa());
            postojecaVezba.setOpis(vezba.getOpis());
            postojecaVezba.setNivoTezine(vezba.getNivoTezine());
        }
    }
}

public void deleteVezba(Long id) {
    vezbe.removeIf(vezba -> vezba.getId().equals(id));
}
public Trening findTreningById(Long id) {
    for (Trening trening : treninzi) {
        if (trening.getId().equals(id)) {
            return trening;
        }
    }
    return null;
}

public void saveTrening(Trening trening) {
    if (trening.getId() == null) {
        Long noviId = treninzi.stream()
                .mapToLong(Trening::getId)
                .max()
                .orElse(0) + 1;

        trening.setId(noviId);
        treninzi.add(trening);
    } else {
        Trening postojeciTrening = findTreningById(trening.getId());

        if (postojeciTrening != null) {
            postojeciTrening.setKorisnikId(trening.getKorisnikId());
            postojeciTrening.setDatum(trening.getDatum());
            postojeciTrening.setTipTreninga(trening.getTipTreninga());
            postojeciTrening.setTrajanjeMinuta(trening.getTrajanjeMinuta());
            postojeciTrening.setPotroseneKalorije(trening.getPotroseneKalorije());
            postojeciTrening.setNapomena(trening.getNapomena());
        }
    }
}

public void deleteTrening(Long id) {
    treninzi.removeIf(trening -> trening.getId().equals(id));
    stavkeTreninga.removeIf(stavka -> stavka.getTreningId().equals(id));
}
public StavkaTreninga findStavkaTreningaById(Long id) {
    for (StavkaTreninga stavka : stavkeTreninga) {
        if (stavka.getId().equals(id)) {
            return stavka;
        }
    }
    return null;
}

public void saveStavkaTreninga(StavkaTreninga stavkaTreninga) {
    if (stavkaTreninga.getId() == null) {
        Long noviId = stavkeTreninga.stream()
                .mapToLong(StavkaTreninga::getId)
                .max()
                .orElse(0) + 1;

        stavkaTreninga.setId(noviId);
        stavkeTreninga.add(stavkaTreninga);
    } else {
        StavkaTreninga postojecaStavka = findStavkaTreningaById(stavkaTreninga.getId());

        if (postojecaStavka != null) {
            postojecaStavka.setTreningId(stavkaTreninga.getTreningId());
            postojecaStavka.setVezbaId(stavkaTreninga.getVezbaId());
            postojecaStavka.setBrojSerija(stavkaTreninga.getBrojSerija());
            postojecaStavka.setBrojPonavljanja(stavkaTreninga.getBrojPonavljanja());
            postojecaStavka.setTezina(stavkaTreninga.getTezina());
        }
    }
}

public void deleteStavkaTreninga(Long id) {
    stavkeTreninga.removeIf(stavka -> stavka.getId().equals(id));
}
public Napredak findNapredakById(Long id) {
    for (Napredak napredak : napredakLista) {
        if (napredak.getId().equals(id)) {
            return napredak;
        }
    }
    return null;
}

public void saveNapredak(Napredak napredak) {
    if (napredak.getId() == null) {
        Long noviId = napredakLista.stream()
                .mapToLong(Napredak::getId)
                .max()
                .orElse(0) + 1;

        napredak.setId(noviId);
        napredakLista.add(napredak);
    } else {
        Napredak postojeciNapredak = findNapredakById(napredak.getId());

        if (postojeciNapredak != null) {
            postojeciNapredak.setKorisnikId(napredak.getKorisnikId());
            postojeciNapredak.setDatum(napredak.getDatum());
            postojeciNapredak.setTelesnaTezina(napredak.getTelesnaTezina());
            postojeciNapredak.setObimStruka(napredak.getObimStruka());
            postojeciNapredak.setObimKukova(napredak.getObimKukova());
            postojeciNapredak.setKomentar(napredak.getKomentar());
        }
    }
}

public void deleteNapredak(Long id) {
    napredakLista.removeIf(napredak -> napredak.getId().equals(id));
}
}