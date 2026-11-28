package arrays;

/** Encontrar o maior elemento de uma matriz. */
public class Exercicio33 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(2, 3);
        int maior = matriz[0][0];
        for (int[] linha : matriz) {
            for (int valor : linha) {
                maior = Math.max(maior, valor);
            }
        }
        System.out.println("Maior: " + maior);
    }
}
