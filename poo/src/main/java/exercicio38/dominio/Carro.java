package exercicio38.dominio;

/** Exercício 38: Aumentar velocidade do carro. */
public class Carro {

	public String nome;
	public String modelo;
	public int ano;
	public double velocidadeAtual;

	public void acelerar(double valor) {
		velocidadeAtual += valor;
	}

}
