package exercicio01;

public class Exercicio1 {

    public void emitirRecibo(String cliente, int quantidade, double precoUnitario) {
        double subtotal = calcularSubtotal(quantidade, precoUnitario);
        double imposto = calcularImposto(subtotal);
        double total = subtotal + imposto;

        imprimirDetalhes(cliente, quantidade, precoUnitario, subtotal, imposto, total);
        validarValorDaCompra(total);
    }


    private double calcularSubtotal(int quantidade, double precoUnitario) {
        return quantidade * precoUnitario;
    }

    private double calcularImposto(double subtotal) {
        return subtotal * 0.10;
    }

    private void imprimirDetalhes(String cliente, int qtd, double preco, double sub, double imp, double total) {
        System.out.println("Cliente: " + cliente);
        System.out.println("Quantidade: " + qtd);
        System.out.println("Preço unitário: R$ " + preco);
        System.out.println("Subtotal: R$ " + sub);
        System.out.println("Imposto: R$ " + imp);
        System.out.println("Total: R$ " + total);
    }

    private void validarValorDaCompra(double total) {
        if (total > 500) {
            System.out.println("Compra de alto valor");
        } else {
            System.out.println("Compra comum");
        }
    }

}
