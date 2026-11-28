package exercicio35.test;

import exercicio35.dominio.Carro;

/** Execute o main para conferir a solução do exercício 35. */
public class CarroTest01 {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		carro1.nome = "Gol";
		carro1.modelo = "Passeio";
		carro1.ano = 2015;
		carro1.velocidadeAtual = 90;

		Carro carro2 = new Carro();
		carro2.nome = "Onix";
		carro2.modelo = "Passeio";
		carro2.ano = 2020;
		carro2.velocidadeAtual = 80;

		carro1.imprimirMulta(80);

		carro2.imprimirMulta(80);
	}

}
