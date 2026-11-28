package exercicio43.dominio;

/** Exercício 43: Cadastrar produto. */
public class CadastroProduto {

	public void cadastrar(Produto produto, String nome, double preco, int quantidade) {
		produto.nome = nome;
		produto.preco = preco;
		produto.quantidade = quantidade;
	}

}
