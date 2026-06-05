package com.it355.fitlife.model;

public class Trening {

    private Long id;
    private Long korisnikId;
    private String datum;
    private String tipTreninga;
    private int trajanjeMinuta;
    private int potroseneKalorije;
    private String napomena;

    public Trening() {
    }

    public Trening(Long id, Long korisnikId, String datum, String tipTreninga, int trajanjeMinuta, int potroseneKalorije, String napomena) {
        this.id = id;
        this.korisnikId = korisnikId;
        this.datum = datum;
        this.tipTreninga = tipTreninga;
        this.trajanjeMinuta = trajanjeMinuta;
        this.potroseneKalorije = potroseneKalorije;
        this.napomena = napomena;
    }

    public Long getId() {
        return id;
    }

    public Long getKorisnikId() {
        return korisnikId;
    }

    public String getDatum() {
        return datum;
    }

    public String getTipTreninga() {
        return tipTreninga;
    }

    public int getTrajanjeMinuta() {
        return trajanjeMinuta;
    }

    public int getPotroseneKalorije() {
        return potroseneKalorije;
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

    public void setDatum(String datum) {
        this.datum = datum;
    }

    public void setTipTreninga(String tipTreninga) {
        this.tipTreninga = tipTreninga;
    }

    public void setTrajanjeMinuta(int trajanjeMinuta) {
        this.trajanjeMinuta = trajanjeMinuta;
    }

    public void setPotroseneKalorije(int potroseneKalorije) {
        this.potroseneKalorije = potroseneKalorije;
    }

    public void setNapomena(String napomena) {
        this.napomena = napomena;
    }
}