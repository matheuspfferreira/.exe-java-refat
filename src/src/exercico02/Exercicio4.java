package exercico02;

public class Exercicio4 {

    public void verificarDesconto(double totalCompra, boolean clientePremium, int quantidadeItens) {
        boolean descontoPorVolume = totalCompra >= 300 && quantidadeItens >= 3;
        boolean descontoClienteEspecial = clientePremium && totalCompra >= 150;

        if (descontoPorVolume || descontoClienteEspecial) {
            System.out.println("Desconto aplicado");
        } else {
            System.out.println("Sem desconto");
        }
    }
}
