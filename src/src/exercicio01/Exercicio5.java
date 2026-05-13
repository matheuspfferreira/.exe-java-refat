package exercicio01;

public class Exercicio5 {

    public void avaliarEmprestimo(String cliente, double renda, double valorSolicitado) {
        double limite = calcularLimite(renda);
        double parcela = calcularParcela(valorSolicitado);

        imprimirDadosAvaliacao(cliente, renda, valorSolicitado, parcela, limite);
        processarResultado(parcela, limite);
    }

    private double calcularLimite(double renda) {
        return renda * 0.3;
    }

    private double calcularParcela(double valorSolicitado) {
        return valorSolicitado / 12;
    }

    private void imprimirDadosAvaliacao(String nome, double renda, double valor, double parcela, double limite) {
        System.out.println("Cliente: " + nome);
        System.out.println("Renda mensal: R$ " + renda);
        System.out.println("Valor solicitado: R$ " + valor);
        System.out.println("Parcela estimada: R$ " + parcela);
        System.out.println("Limite recomendado: R$ " + limite);
    }

    private void processarResultado(double parcela, double limite) {
        if (parcela <= limite) {
            System.out.println("Empréstimo aprovado");
        } else {
            System.out.println("Empréstimo negado");
        }
    }

}
