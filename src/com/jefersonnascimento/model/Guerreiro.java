package com.jefersonnascimento.model;

public class Guerreiro extends Heroi {

    public Guerreiro(String nome) {
        super(nome, "espada");
    }

    @Override
    public void atacar() {
        System.out.println(super.getNome() + ": Ataca com espada!");
    }
}
