package arrays;

/** Cadastrar o estoque e consultar a quantidade de um produto pelo nome. */
public class Exercicio30 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        String[] produtos = dados.textos("Produto", 4);
        int[] estoque = dados.inteiros("Quantidade na mesma ordem", produtos.length);
        int indice = Dados.indice(produtos, dados.texto("Produto a consultar"));
        if (indice >= 0) {
            System.out.printf("%s: %d unidade(s)%n", produtos[indice], estoque[indice]);
        } else {
            System.out.println("Produto não encontrado.");
        }
    }
}
