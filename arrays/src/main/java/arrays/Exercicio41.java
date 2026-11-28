package arrays;

/** Exibir a diagonal secundária de uma matriz quadrada. */
public class Exercicio41 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(3, 3);
        int[] diagonal = new int[matriz.length];
        for (int i = 0; i < matriz.length; i++) {
            diagonal[i] = matriz[i][matriz.length - 1 - i];
        }
        Dados.mostrar(diagonal);
    }
}
