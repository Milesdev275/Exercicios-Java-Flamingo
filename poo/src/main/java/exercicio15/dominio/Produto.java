package exercicio15.dominio;

/** Exercício 15: Produto caro ou barato. */
public class Produto {

	public String nome;
	public double preco;
	public int quantidade;

	public String verificarCategoria() {
		if (preco >= 1000) {
			return "Produto caro";
		}

		return "Produto barato";
	}

}
