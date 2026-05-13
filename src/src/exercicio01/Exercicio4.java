package exercicio01;

public class Exercicio4 {

    public void finalizarVenda(String produto, int quantidade, double preco, boolean entregaExpressa) {
        double subtotal = calcularSubtotal(quantidade, preco);
        double frete = calcularFrete(entregaExpressa);
        double total = subtotal + frete;

        imprimirCupom(produto, quantidade, preco, frete, total);
        exibirStatusEntrega(entregaExpressa);
    }

    private double calcularSubtotal(int quantidade, double preco) {
        return quantidade * preco;
    }

    private double calcularFrete(boolean entregaExpressa) {
        return entregaExpressa ? 40.0 : 20.0;
    }

    private void imprimirCupom(String produto, int qtd, double preco, double frete, double total) {
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + qtd);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Frete: R$ " + frete);
        System.out.println("Total: R$ " + total);
    }

    private void exibirStatusEntrega(boolean entregaExpressa) {
        String tipo = entregaExpressa ? "expressa" : "comum";
        System.out.println("Entrega " + tipo + " selecionada");
    }

}
