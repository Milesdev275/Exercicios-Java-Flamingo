package arrays;

/** Multiplicar uma matriz por um fator. */
public class Exercicio47 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        int[][] matriz = dados.matriz(2, 3);
        int fator = dados.inteiro("Fator");
        for (int[] linha : matriz) {
            long[] resultado = new long[linha.length];
            for (int coluna = 0; coluna < linha.length; coluna++) {
                resultado[coluna] = (long) linha[coluna] * fator;
            }
            System.out.println(java.util.Arrays.toString(resultado));
        }
    }
}
