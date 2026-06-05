package com.it355.fitlife.model;

public class Vezba {

    private Long id;
    private String naziv;
    private String misicnaGrupa;
    private String opis;
    private String nivoTezine;

    public Vezba() {
    }

    public Vezba(Long id, String naziv, String misicnaGrupa, String opis, String nivoTezine) {
        this.id = id;
        this.naziv = naziv;
        this.misicnaGrupa = misicnaGrupa;
        this.opis = opis;
        this.nivoTezine = nivoTezine;
    }

    public Long getId() {
        return id;
    }

    public String getNaziv() {
        return naziv;
    }

    public String getMisicnaGrupa() {
        return misicnaGrupa;
    }

    public String getOpis() {
        return opis;
    }

    public String getNivoTezine() {
        return nivoTezine;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public void setMisicnaGrupa(String misicnaGrupa) {
        this.misicnaGrupa = misicnaGrupa;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public void setNivoTezine(String nivoTezine) {
        this.nivoTezine = nivoTezine;
    }
}