package arrays;

/** Somar todos os elementos de uma matriz. */
public class Exercicio32 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(2, 3);
        long soma = 0;
        for (int[] linha : matriz) {
            for (int valor : linha) {
                soma += valor;
            }
        }
        System.out.println("Soma: " + soma);
    }
}
