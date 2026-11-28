package exercicio35.dominio;

/** Exercício 35: Mensagem de multa. */
public class Carro {

	public String nome;
	public String modelo;
	public int ano;
	public double velocidadeAtual;

	public boolean isMultado(int limiteDaVia) {
		return velocidadeAtual > limiteDaVia;
	}

	public void imprimirMulta(int limiteDaVia) {
		if (isMultado(limiteDaVia)) {
			System.out.println("Você tem uma multa para pagar");
		} else {
			System.out.println("Zero multas");
		}
	}

}
