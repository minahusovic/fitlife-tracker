package com.it355.fitlife.model;

public class Napredak {

    private Long id;
    private Long korisnikId;
    private String datum;
    private double telesnaTezina;
    private double obimStruka;
    private double obimKukova;
    private String komentar;

    public Napredak() {
    }

    public Napredak(Long id, Long korisnikId, String datum, double telesnaTezina, double obimStruka, double obimKukova, String komentar) {
        this.id = id;
        this.korisnikId = korisnikId;
        this.datum = datum;
        this.telesnaTezina = telesnaTezina;
        this.obimStruka = obimStruka;
        this.obimKukova = obimKukova;
        this.komentar = komentar;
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

    public double getTelesnaTezina() {
        return telesnaTezina;
    }

    public double getObimStruka() {
        return obimStruka;
    }

    public double getObimKukova() {
        return obimKukova;
    }

    public String getKomentar() {
        return komentar;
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

    public void setTelesnaTezina(double telesnaTezina) {
        this.telesnaTezina = telesnaTezina;
    }

    public void setObimStruka(double obimStruka) {
        this.obimStruka = obimStruka;
    }

    public void setObimKukova(double obimKukova) {
        this.obimKukova = obimKukova;
    }

    public void setKomentar(String komentar) {
        this.komentar = komentar;
    }
}