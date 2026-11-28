package exercicio50.dominio;

/** Exercício 50: Sistema completo simples. */
public class Carro {

	public String nome;
	public String modelo;
	public int ano;
	public double velocidadeAtual;

	public boolean isMultado(int limiteDaVia) {
		return velocidadeAtual > limiteDaVia;
	}

	public String gerarMensagemMulta(int limiteDaVia) {
		if (isMultado(limiteDaVia)) {
			return "Passou do limite da via";
		}

		return "Não passou do limite da via";
	}

}
