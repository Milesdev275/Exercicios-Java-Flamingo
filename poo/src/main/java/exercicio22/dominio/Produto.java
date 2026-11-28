package exercicio22.dominio;

/** Exercício 22: Aumentar preço do produto. */
public class Produto {

	public String nome;
	public double preco;
	public int quantidade;

	public double aumentarPreco(double porcentagem) {
		return preco + preco * porcentagem / 100;
	}

}
