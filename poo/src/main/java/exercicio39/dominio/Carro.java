package exercicio39.dominio;

/** Exercício 39: Frear o carro. */
public class Carro {

	public String nome;
	public String modelo;
	public int ano;
	public double velocidadeAtual;

	public void frear(double valor) {
		velocidadeAtual -= valor;

		if (velocidadeAtual < 0) {
			velocidadeAtual = 0;
		}
	}

}
