package exercicio14.dominio;

/** Exercício 14: Produto com valor total. */
public class Produto {

	public String nome;
	public double preco;
	public int quantidade;

	public double calcularValorTotal() {
		return preco * quantidade;
	}

}
