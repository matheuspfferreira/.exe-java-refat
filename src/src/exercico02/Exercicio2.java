package exercico02;

public class Exercicio2 {

    public void verificarAcesso(boolean usuarioAtivo, boolean senhaCorreta, boolean admin, boolean bloqueado) {
        boolean usuarioValido = usuarioAtivo && senhaCorreta && !bloqueado;
        boolean acessoAdmin = admin && senhaCorreta;

        if (usuarioValido || acessoAdmin) {
            System.out.println("Acesso liberado");
        } else {
            System.out.println("Acesso negado");
        }
    }

}
