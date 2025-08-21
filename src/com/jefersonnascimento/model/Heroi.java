package com.jefersonnascimento.model;

public abstract class Heroi  {
    private String nome;
    private String poder;

    public Heroi(String nome, String poder) {
        this.nome = nome;
        this.poder = poder;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPoder() {
        return poder;
    }

    public void setPoder(String poder) {
        this.poder = poder;
    }

    public String getNome() {
        return nome;
    }

    public abstract void atacar();
    }

