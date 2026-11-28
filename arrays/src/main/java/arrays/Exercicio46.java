package arrays;

/** Trocar a primeira e a terceira coluna de uma matriz. */
public class Exercicio46 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(3, 3);
        for (int[] linha : matriz) {
            int primeiroValor = linha[0];
            linha[0] = linha[2];
            linha[2] = primeiroValor;
        }
        Dados.mostrar(matriz);
    }
}
