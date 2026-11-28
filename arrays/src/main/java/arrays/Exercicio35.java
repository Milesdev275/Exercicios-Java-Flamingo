package arrays;

/** Calcular a soma de cada linha de uma matriz. */
public class Exercicio35 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(2, 3);
        for (int linha = 0; linha < matriz.length; linha++) {
            long soma = 0;
            for (int valor : matriz[linha]) {
                soma += valor;
            }
            System.out.printf("Linha %d: %d%n", linha + 1, soma);
        }
    }
}
