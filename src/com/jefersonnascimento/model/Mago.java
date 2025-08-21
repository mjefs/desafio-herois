package com.jefersonnascimento.model;

public class Mago extends Heroi {

    public Mago(String nome) {
        super(nome, "bola de fogo");
    }

    @Override
    public void atacar() {
        System.out.println(super.getNome() + ": Lança bola de fogo!");
    }
}
