package repeticao;

/** Exibir a tabuada de um número. */
public class Exercicio03 {
    public static void main(String[] args) {
        int numero = new Entrada().inteiro("Número da tabuada");
        for (int fator = 1; fator <= 10; fator++) {
            System.out.printf("%d x %d = %d%n", numero, fator, (long) numero * fator);
        }
    }
}
