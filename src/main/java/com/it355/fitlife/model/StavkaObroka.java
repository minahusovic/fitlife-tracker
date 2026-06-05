package com.it355.fitlife.model;

public class StavkaObroka {

    private Long id;
    private Long obrokId;
    private Long namirnicaId;
    private double kolicinaGrama;

    public StavkaObroka() {
    }

    public StavkaObroka(Long id, Long obrokId, Long namirnicaId, double kolicinaGrama) {
        this.id = id;
        this.obrokId = obrokId;
        this.namirnicaId = namirnicaId;
        this.kolicinaGrama = kolicinaGrama;
    }

    public double izracunajKalorije(Namirnica namirnica) {
        if (namirnica == null) {
            return 0;
        }
        return namirnica.getKalorijeNa100g() * kolicinaGrama / 100;
    }

    public double izracunajProteine(Namirnica namirnica) {
        if (namirnica == null) {
            return 0;
        }
        return namirnica.getProteiniNa100g() * kolicinaGrama / 100;
    }

    public double izracunajUgljeneHidrate(Namirnica namirnica) {
        if (namirnica == null) {
            return 0;
        }
        return namirnica.getUgljeniHidratiNa100g() * kolicinaGrama / 100;
    }

    public double izracunajMasti(Namirnica namirnica) {
        if (namirnica == null) {
            return 0;
        }
        return namirnica.getMastiNa100g() * kolicinaGrama / 100;
    }

    public Long getId() {
        return id;
    }

    public Long getObrokId() {
        return obrokId;
    }

    public Long getNamirnicaId() {
        return namirnicaId;
    }

    public double getKolicinaGrama() {
        return kolicinaGrama;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setObrokId(Long obrokId) {
        this.obrokId = obrokId;
    }

    public void setNamirnicaId(Long namirnicaId) {
        this.namirnicaId = namirnicaId;
    }

    public void setKolicinaGrama(double kolicinaGrama) {
        this.kolicinaGrama = kolicinaGrama;
    }
}