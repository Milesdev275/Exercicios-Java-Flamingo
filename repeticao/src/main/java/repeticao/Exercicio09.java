package repeticao;

/** Simular até três tentativas de entrada com um código de demonstração. */
public class Exercicio09 {
    public static void main(String[] args) {
        Entrada entrada = new Entrada();
        final String codigoDeDemonstracao = "AZUL";
        for (int tentativa = 1; tentativa <= 3; tentativa++) {
            if (entrada.texto("Código de demonstração").equals(codigoDeDemonstracao)) {
                System.out.println("Acesso concedido.");
                return;
            }
            System.out.println("Tentativas restantes: " + (3 - tentativa));
        }
        System.out.println("Acesso negado.");
    }
}
