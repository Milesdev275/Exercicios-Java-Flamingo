package arrays;

/** Ler e exibir uma matriz com duas linhas e três colunas. */
public class Exercicio31 {
    public static void main(String[] args) {
        int[][] matriz = new Dados().matriz(2, 3);
        Dados.mostrar(matriz);
    }
}
