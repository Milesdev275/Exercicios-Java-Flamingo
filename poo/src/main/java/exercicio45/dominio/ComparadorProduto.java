package exercicio45.dominio;

/** Exercício 45: Comparar dois produtos. */
public class ComparadorProduto {

	// Em caso de empate, retorna o primeiro produto.
	public Produto retornarProdutoMaisCaro(Produto produto1, Produto produto2) {
		if (produto1.preco >= produto2.preco) {
			return produto1;
		}

		return produto2;
	}

}
