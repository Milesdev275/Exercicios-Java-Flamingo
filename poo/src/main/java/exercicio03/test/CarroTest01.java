package exercicio03.test;

import exercicio03.dominio.Carro;

/** Execute o main para conferir a solução do exercício 3. */
public class CarroTest01 {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		carro1.nome = "Onix";
		carro1.modelo = "Passeio";
		carro1.ano = 2020;

		Carro carro2 = new Carro();
		carro2.nome = "Gol";
		carro2.modelo = "Passeio";
		carro2.ano = 2008;

		System.out.println("nome: " + carro1.nome);
		System.out.println("modelo: " + carro1.modelo);
		System.out.println("ano: " + carro1.ano);
		System.out.println("nome: " + carro2.nome);
		System.out.println("modelo: " + carro2.modelo);
		System.out.println("ano: " + carro2.ano);
	}

}
