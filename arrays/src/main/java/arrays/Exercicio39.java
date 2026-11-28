package arrays;

/** Exibir a diagonal principal de uma matriz quadrada. */
public class Exercicio39 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(3, 3);
        int[] diagonal = new int[matriz.length];
        for (int i = 0; i < matriz.length; i++) {
            diagonal[i] = matriz[i][i];
        }
        Dados.mostrar(diagonal);
    }
}
