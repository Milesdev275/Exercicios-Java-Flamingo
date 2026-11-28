package arrays;

/** Contar os números pares de uma matriz. */
public class Exercicio42 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(2, 3);
        int pares = 0;
        for (int[] linha : matriz) {
            for (int valor : linha) {
                if (valor % 2 == 0) {
                    pares++;
                }
            }
        }
        System.out.println("Pares: " + pares);
    }
}
