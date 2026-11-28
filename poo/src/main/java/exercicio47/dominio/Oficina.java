package exercicio47.dominio;

/** Exercício 47: Trocar velocidades entre carros. */
public class Oficina {

	public void trocarVelocidades(Carro carro1, Carro carro2) {
		double velocidadeTemporaria = carro1.velocidadeAtual;

		carro1.velocidadeAtual = carro2.velocidadeAtual;

		carro2.velocidadeAtual = velocidadeTemporaria;
	}

}
