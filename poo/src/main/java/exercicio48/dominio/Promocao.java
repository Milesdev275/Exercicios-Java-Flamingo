package exercicio48.dominio;

/** Exercício 48: Alterar preço de produto por referência. */
public class Promocao {

	// Altera o atributo do mesmo objeto recebido como parâmetro.
	public void aplicarDesconto(Produto produto, double porcentagem) {
		produto.preco -= produto.preco * porcentagem / 100;
	}

}
