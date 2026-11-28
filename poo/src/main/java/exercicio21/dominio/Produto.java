package exercicio21.dominio;

/** Exercício 21: Aplicar desconto em produto. */
public class Produto {

	public String nome;
	public double preco;
	public int quantidade;

	// Retorna o preço calculado sem alterar o atributo preco.
	public double aplicarDesconto(double porcentagem) {
		return preco - preco * porcentagem / 100;
	}

}
