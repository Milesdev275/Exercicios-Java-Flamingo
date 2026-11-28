package exercicio47.test;

import exercicio47.dominio.Carro;
import exercicio47.dominio.Oficina;

/** Execute o main para conferir a solução do exercício 47. */
public class OficinaTest01 {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		carro1.nome = "Gol";
		carro1.modelo = "Passeio";
		carro1.ano = 2015;
		carro1.velocidadeAtual = 40;

		Carro carro2 = new Carro();
		carro2.nome = "Onix";
		carro2.modelo = "Passeio";
		carro2.ano = 2020;
		carro2.velocidadeAtual = 80;

		System.out.println("Antes: " + carro1.velocidadeAtual + " e " + carro2.velocidadeAtual);

		Oficina oficina = new Oficina();
		oficina.trocarVelocidades(carro1, carro2);

		System.out.println("Depois: " + carro1.velocidadeAtual + " e " + carro2.velocidadeAtual);
	}

}
