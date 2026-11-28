package arrays;

/** Encontrar o menor elemento de uma matriz. */
public class Exercicio34 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(2, 3);
        int menor = matriz[0][0];
        for (int[] linha : matriz) {
            for (int valor : linha) {
                menor = Math.min(menor, valor);
            }
        }
        System.out.println("Menor: " + menor);
    }
}
