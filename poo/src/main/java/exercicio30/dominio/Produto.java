package exercicio30.dominio;

/** Exercício 30: Verificar estoque mínimo. */
public class Produto {

	public String nome;
	public double preco;
	public int quantidade;

	public boolean estoqueBaixo(int quantidadeMinima) {
		return quantidade < quantidadeMinima;
	}

}
