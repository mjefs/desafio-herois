package com.jefersonnascimento.model;

public class Arqueiro extends Heroi {

    public Arqueiro(String nome) {
        super(nome, "arco e flecha");
    }

    @Override
    public void atacar() {
        System.out.println(super.getNome() + ": Dispara flecha!");
    }
}