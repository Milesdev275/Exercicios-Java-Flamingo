package arrays;

/** Calcular a transposta de uma matriz retangular. */
public class Exercicio48 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(2, 3);
        int[][] transposta = new int[matriz[0].length][matriz.length];
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                transposta[coluna][linha] = matriz[linha][coluna];
            }
        }
        Dados.mostrar(transposta);
    }
}
