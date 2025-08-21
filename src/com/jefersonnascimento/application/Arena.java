package com.jefersonnascimento.application;

import com.jefersonnascimento.model.Arqueiro;
import com.jefersonnascimento.model.Guerreiro;
import com.jefersonnascimento.model.Heroi;
import com.jefersonnascimento.model.Mago;

import java.util.Scanner;

public class Arena {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Escolha os heróis para o duelo:");
            System.out.println("1 - Guerreiro");
            System.out.println("2 - Mago");
            System.out.println("3 - Arqueiro");

            System.out.print("Escolha o primeiro herói (1-3): ");
            int escolha1 = sc.nextInt();

            System.out.print("Escolha o segundo herói (1-3): ");
            int escolha2 = sc.nextInt();

            Heroi heroi1 = criarHeroi(escolha1);
            Heroi heroi2 = criarHeroi(escolha2);

            System.out.println("\nHeróis escolhidos: " + heroi1.getNome() + " vs " + heroi2.getNome());
            heroi1.atacar();
            heroi2.atacar();

            sc.close();
        }

         public static Heroi criarHeroi(int escolha) {
        switch (escolha) {
            case 1: return new Guerreiro("Guerreiro");
            case 2: return new Mago("Mago");
            case 3: return new Arqueiro("Arqueiro");
            default: return new Guerreiro("Guerreiro"); // padrão seguro
        }
         }
}
