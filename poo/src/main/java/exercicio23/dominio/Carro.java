package exercicio23.dominio;

/** Exercício 23: Verificar multa do carro. */
public class Carro {

	public String nome;
	public String modelo;
	public int ano;
	public double velocidadeAtual;

	public boolean isMultado(int limiteDaVia) {
		return velocidadeAtual > limiteDaVia;
	}

}
