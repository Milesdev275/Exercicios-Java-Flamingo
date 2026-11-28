package exercicio32.test;

import exercicio32.dominio.Carro;
import exercicio32.dominio.ImpressoraCarro;

/** Execute o main para conferir a solução do exercício 32. */
public class CarroTest01 {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		carro1.nome = "Gol";
		carro1.modelo = "Passeio";
		carro1.ano = 2015;
		carro1.velocidadeAtual = 60;

		Carro carro2 = new Carro();
		carro2.nome = "Onix";
		carro2.modelo = "Passeio";
		carro2.ano = 2020;
		carro2.velocidadeAtual = 80;

		ImpressoraCarro impressora = new ImpressoraCarro();
		impressora.imprime(carro1);
		impressora.imprime(carro2);
	}

}
