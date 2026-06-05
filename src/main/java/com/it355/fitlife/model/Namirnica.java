package com.it355.fitlife.model;

public class Namirnica {

    private Long id;
    private String naziv;
    private double kalorijeNa100g;
    private double proteiniNa100g;
    private double ugljeniHidratiNa100g;
    private double mastiNa100g;

    public Namirnica() {
    }

    public Namirnica(Long id, String naziv, double kalorijeNa100g, double proteiniNa100g, double ugljeniHidratiNa100g, double mastiNa100g) {
        this.id = id;
        this.naziv = naziv;
        this.kalorijeNa100g = kalorijeNa100g;
        this.proteiniNa100g = proteiniNa100g;
        this.ugljeniHidratiNa100g = ugljeniHidratiNa100g;
        this.mastiNa100g = mastiNa100g;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getKalorijeNa100g() {
        return kalorijeNa100g;
    }

    public void setKalorijeNa100g(double kalorijeNa100g) {
        this.kalorijeNa100g = kalorijeNa100g;
    }

    public double getProteiniNa100g() {
        return proteiniNa100g;
    }

    public void setProteiniNa100g(double proteiniNa100g) {
        this.proteiniNa100g = proteiniNa100g;
    }

    public double getUgljeniHidratiNa100g() {
        return ugljeniHidratiNa100g;
    }

    public void setUgljeniHidratiNa100g(double ugljeniHidratiNa100g) {
        this.ugljeniHidratiNa100g = ugljeniHidratiNa100g;
    }

    public double getMastiNa100g() {
        return mastiNa100g;
    }

    public void setMastiNa100g(double mastiNa100g) {
        this.mastiNa100g = mastiNa100g;
    }
}