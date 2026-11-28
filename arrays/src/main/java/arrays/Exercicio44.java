package arrays;

/** Mostrar todas as coordenadas onde um valor aparece. */
public class Exercicio44 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        int[][] matriz = dados.matriz(2, 3);
        int procurado = dados.inteiro("Valor procurado");
        boolean encontrado = false;
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                if (matriz[linha][coluna] == procurado) {
                    System.out.printf("Linha %d, coluna %d%n", linha + 1, coluna + 1);
                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("Valor não encontrado.");
        }
    }
}
