package exercicio38.test;

import exercicio38.dominio.Carro;

/** Execute o main para conferir a solução do exercício 38. */
public class CarroTest01 {

	public static void main(String[] args) {
		Carro carro = new Carro();
		carro.nome = "Onix";
		carro.modelo = "Passeio";
		carro.ano = 2020;
		carro.velocidadeAtual = 40;

		System.out.println("Velocidade antes: " + carro.velocidadeAtual);

		carro.acelerar(20);

		System.out.println("Velocidade depois: " + carro.velocidadeAtual);
	}

}
