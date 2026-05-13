package org.exercicios_04;

public class Ex4_2 {
    public void verificarMedia(double prova1, double prova2) {
        if ((prova1 + prova2) / 2 >= 6.0) {
            System.out.println("Aluno aprovado");
        } else {
            System.out.println("Aluno reprovado");
        }
    }
}
