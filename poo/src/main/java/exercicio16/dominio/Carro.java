package exercicio16.dominio;

/** Exercício 16: Carro antigo ou novo. */
public class Carro {

	public String nome;
	public String modelo;
	public int ano;
	public double velocidadeAtual;

	public String verificarIdadeDoCarro() {
		if (ano < 2010) {
			return "Carro antigo";
		}

		return "Carro novo";
	}

}
