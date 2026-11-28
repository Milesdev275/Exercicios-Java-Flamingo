package arrays;

/** Trocar a primeira e a terceira linha de uma matriz. */
public class Exercicio45 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(3, 3);
        int[] primeiraLinha = matriz[0];
        matriz[0] = matriz[2];
        matriz[2] = primeiraLinha;
        Dados.mostrar(matriz);
    }
}
