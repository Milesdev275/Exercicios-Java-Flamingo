package exercicio27.dominio;

/** Exercício 27: Calcular frete do produto. */
public class Produto {

	public String nome;
	public double preco;
	public int quantidade;

	public double calcularFrete(double taxaFrete) {
		return preco + taxaFrete;
	}

}
