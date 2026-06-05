package com.it355.fitlife.model;

public class StavkaTreninga {

    private Long id;
    private Long treningId;
    private Long vezbaId;
    private int brojSerija;
    private int brojPonavljanja;
    private double tezina;

    public StavkaTreninga() {
    }

    public StavkaTreninga(Long id, Long treningId, Long vezbaId, int brojSerija, int brojPonavljanja, double tezina) {
        this.id = id;
        this.treningId = treningId;
        this.vezbaId = vezbaId;
        this.brojSerija = brojSerija;
        this.brojPonavljanja = brojPonavljanja;
        this.tezina = tezina;
    }

    public Long getId() {
        return id;
    }

    public Long getTreningId() {
        return treningId;
    }

    public Long getVezbaId() {
        return vezbaId;
    }

    public int getBrojSerija() {
        return brojSerija;
    }

    public int getBrojPonavljanja() {
        return brojPonavljanja;
    }

    public double getTezina() {
        return tezina;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTreningId(Long treningId) {
        this.treningId = treningId;
    }

    public void setVezbaId(Long vezbaId) {
        this.vezbaId = vezbaId;
    }

    public void setBrojSerija(int brojSerija) {
        this.brojSerija = brojSerija;
    }

    public void setBrojPonavljanja(int brojPonavljanja) {
        this.brojPonavljanja = brojPonavljanja;
    }

    public void setTezina(double tezina) {
        this.tezina = tezina;
    }
}