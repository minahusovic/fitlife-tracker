package com.it355.fitlife.model;

public class Obrok {

    private Long id;
    private Long korisnikId;
    private String tipObroka;
    private String datum;
    private String napomena;

    public Obrok() {
    }

    public Obrok(Long id, Long korisnikId, String tipObroka, String datum, String napomena) {
        this.id = id;
        this.korisnikId = korisnikId;
        this.tipObroka = tipObroka;
        this.datum = datum;
        this.napomena = napomena;
    }

    public Long getId() {
        return id;
    }

    public Long getKorisnikId() {
        return korisnikId;
    }

    public String getTipObroka() {
        return tipObroka;
    }

    public String getDatum() {
        return datum;
    }

    public String getNapomena() {
        return napomena;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setKorisnikId(Long korisnikId) {
        this.korisnikId = korisnikId;
    }

    public void setTipObroka(String tipObroka) {
        this.tipObroka = tipObroka;
    }

    public void setDatum(String datum) {
        this.datum = datum;
    }

    public void setNapomena(String napomena) {
        this.napomena = napomena;
    }
}