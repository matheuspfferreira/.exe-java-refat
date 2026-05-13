package exercico02;

public class Exercicio1 {

    public void verificarAprovacao(double notaFinal, int frequencia, boolean fezRecuperacao) {
        boolean aprovadoNormal = notaFinal >= 6.0 && frequencia >= 75;
        boolean aprovadoNaRecuperacao = fezRecuperacao && notaFinal >= 5.0 && frequencia >= 80;

        if (aprovadoNormal || aprovadoNaRecuperacao) {
            System.out.println("Aluno aprovado");
        } else {
            System.out.println("Aluno reprovado");
        }
    }
}
