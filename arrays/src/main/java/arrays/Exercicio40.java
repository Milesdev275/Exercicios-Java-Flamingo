package arrays;

/** Calcular a soma da diagonal principal. */
public class Exercicio40 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(3, 3);
        long soma = 0;
        for (int i = 0; i < matriz.length; i++) {
            soma += matriz[i][i];
        }
        System.out.println(soma);
    }
}
