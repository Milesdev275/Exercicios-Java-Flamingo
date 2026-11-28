package exercicio25.dominio;

/** Exercício 25: Verificar maioridade. */
public class Pessoa {

	public String nome;
	public int idade;

	public boolean isMaiorDeIdade(int idadeMinima) {
		return idade >= idadeMinima;
	}

}
