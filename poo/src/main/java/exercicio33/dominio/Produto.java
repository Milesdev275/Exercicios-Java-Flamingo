package exercicio33.dominio;

/** Exercício 33: Imprimir dados do produto. */
public class Produto {

	public String nome;
	public double preco;
	public int quantidade;

	public double calcularValorTotal() {
		return preco * quantidade;
	}

}
