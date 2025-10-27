package org.example.app;

import org.example.model.Disciplina;
import org.example.strategy.Aritmetica;
import org.example.strategy.Geometrica;
import org.example.strategy.MediaStrategy;

public class Main {
    public static void main(String[] args) {

        // --- Teste : Média Aritmética ---
        MediaStrategy estrategia = new Aritmetica();
        Disciplina d = new Disciplina(estrategia);

        d.setNome("Padrões de Desenvolvimento");
        d.setP1(10);
        d.setP2(5);
        d.calcularMedia();

        System.out.printf("\n[Aritmética] Padrões de Desenvolvimento -> P1: %.2f  P2: %.2f  Média: %.2f  \nSituação: %s%n",
                d.getP1(), d.getP2(), d.getMedia(), d.getSituacao());


        // --- Teste 2: Média Geométrica ---
        MediaStrategy geometrica = new Geometrica();
        Disciplina d2 = new Disciplina(geometrica);
        d2.setNome("Física");
        d2.setP1(9);
        d2.setP2(4);
        d2.calcularMedia();

        System.out.printf("\n[Geométrica] %s -> P1: %.2f, P2: %.2f, Média: %.2f, \nSituação: %s%n",
                d2.getNome(), d2.getP1(), d2.getP2(), d2.getMedia(), d2.getSituacao());
    }
}