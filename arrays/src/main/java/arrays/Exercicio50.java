package arrays;

/** Mostrar o estoque total de cada produto em três lojas. */
public class Exercicio50 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        String[] produtos = dados.textos("Produto", 3);
        int[][] estoque = new int[3][];
        for (int loja = 0; loja < estoque.length; loja++) {
            estoque[loja] = dados.inteiros("Loja " + (loja + 1) + ", quantidade do produto", produtos.length);
        }
        for (int produto = 0; produto < produtos.length; produto++) {
            long total = 0;
            for (int[] loja : estoque) {
                total += loja[produto];
            }
            System.out.printf("%s: %d unidade(s)%n", produtos[produto], total);
        }
    }
}
