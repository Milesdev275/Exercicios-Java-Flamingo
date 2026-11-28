package exercicio43.dominio;

/** Exercício 43: Cadastrar produto. */
public class Produto {

	public String nome;
	public double preco;
	public int quantidade;

	public double calcularValorTotal() {
		return preco * quantidade;
	}

}
