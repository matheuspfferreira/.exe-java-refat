package exercicio01;

public class Exercicio2 {

    public void processarMatricula(String aluno, int disciplinas, boolean bolsista) {
        double valorBase = calcularValorBase(disciplinas);
        double desconto = calcularDesconto(valorBase, bolsista);
        double valorFinal = valorBase - desconto;

        imprimirComprovante(aluno, disciplinas, valorBase, desconto, valorFinal);
        notificarStatusPagamento(valorFinal);
    }

    private double calcularValorBase(int disciplinas) {
        return disciplinas * 120.0;
    }

    private double calcularDesconto(double valorBase, boolean bolsista) {
        return bolsista ? (valorBase * 0.4) : 0;
    }

    private void imprimirComprovante(String aluno, int disc, double base, double desc, double total) {
        System.out.println("Aluno: " + aluno);
        System.out.println("Disciplinas: " + disc);
        System.out.println("Valor base: R$ " + base);
        System.out.println("Desconto: R$ " + desc);
        System.out.println("Valor final: R$ " + total);
    }

    private void notificarStatusPagamento(double valorFinal) {
        if (valorFinal == 0) {
            System.out.println("Matrícula gratuita");
        } else {
            System.out.println("Pagamento necessário");
        }
    }

}
