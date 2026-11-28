package exercicio39.test;

import exercicio39.dominio.Carro;

/** Execute o main para conferir a solução do exercício 39. */
public class CarroTest01 {

	public static void main(String[] args) {
		Carro carro = new Carro();
		carro.nome = "Onix";
		carro.modelo = "Passeio";
		carro.ano = 2020;
		carro.velocidadeAtual = 40;
		carro.frear(60);

		System.out.println("Velocidade final: " + carro.velocidadeAtual);
	}

}
