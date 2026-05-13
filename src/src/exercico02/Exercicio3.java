package exercico02;

public class Exercicio3 {

    public void avaliarEntrega(boolean entregouNoPrazo, double nota, boolean justificativaAceita) {
        boolean aceitoNoPrazo = entregouNoPrazo && nota >= 6.0;
        boolean aceitoComAtrasoJustificado = !entregouNoPrazo && justificativaAceita && nota >= 7.0;

        if (aceitoNoPrazo || aceitoComAtrasoJustificado) {
            System.out.println("Trabalho aceito");
        } else {
            System.out.println("Trabalho recusado");
        }
    }

}
