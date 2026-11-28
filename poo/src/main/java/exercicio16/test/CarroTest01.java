package exercicio16.test;

import exercicio16.dominio.Carro;

/** Execute o main para conferir a solução do exercício 16. */
public class CarroTest01 {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		carro1.nome = "Gol";
		carro1.modelo = "Passeio";
		carro1.ano = 2009;

		Carro carro2 = new Carro();
		carro2.nome = "Onix";
		carro2.modelo = "Passeio";
		carro2.ano = 2010;

		System.out.println(carro1.nome + ": " + carro1.verificarIdadeDoCarro());
		System.out.println(carro2.nome + ": " + carro2.verificarIdadeDoCarro());
	}

}
