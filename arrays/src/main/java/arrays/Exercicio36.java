package arrays;

/** Calcular a soma de cada coluna de uma matriz. */
public class Exercicio36 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(2, 3);
        for (int coluna = 0; coluna < matriz[0].length; coluna++) {
            long soma = 0;
            for (int[] linha : matriz) {
                soma += linha[coluna];
            }
            System.out.printf("Coluna %d: %d%n", coluna + 1, soma);
        }
    }
}
