package exercicio01;

public class Exercicio3 {

    public void gerarRelatorioFuncionario(String nome, int horas, double valorHora) {
        double salarioBruto = calcularSalarioBruto(horas, valorHora);
        double desconto = calcularDescontoPrevidenciario(salarioBruto);
        double salarioLiquido = salarioBruto - desconto;

        imprimirRelatorio(nome, horas, valorHora, salarioBruto, desconto, salarioLiquido);
        classificarFaixaSalarial(salarioLiquido);
    }

    private double calcularSalarioBruto(int horas, double valorHora) {
        return horas * valorHora;
    }

    private double calcularDescontoPrevidenciario(double salarioBruto) {
        return salarioBruto * 0.08;
    }

    private void imprimirRelatorio(String nome, int h, double vh, double bruto, double desc, double liquido) {
        System.out.println("Funcionário: " + nome);
        System.out.println("Horas trabalhadas: " + h);
        System.out.println("Valor da hora: R$ " + vh);
        System.out.println("Salário bruto: R$ " + bruto);
        System.out.println("Desconto: R$ " + desc);
        System.out.println("Salário líquido: R$ " + liquido);
    }

    private void classificarFaixaSalarial(double salarioLiquido) {
        if (salarioLiquido >= 3000) {
            System.out.println("Faixa salarial alta");
        } else {
            System.out.println("Faixa salarial comum");
        }
    }

}
