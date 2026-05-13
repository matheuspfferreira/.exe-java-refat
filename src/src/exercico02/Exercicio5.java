package exercico02;

public class Exercicio5 {

    public void verificarReserva(boolean salaDisponivel, int participantes, boolean eventoInstitucional) {
        boolean reservaComumValida = salaDisponivel && participantes <= 40;
        boolean reservaInstitucionalValida = eventoInstitucional && participantes <= 60;

        if (reservaComumValida || reservaInstitucionalValida) {
            System.out.println("Reserva permitida");
        } else {
            System.out.println("Reserva recusada");
        }
    }

}
