package exercicio24.test;

import exercicio24.dominio.Carro;

/** Execute o main para conferir a solução do exercício 24. */
public class CarroTest01 {

	public static void main(String[] args) {
		Carro carro = new Carro();
		carro.nome = "Onix";
		carro.modelo = "Passeio";
		carro.ano = 2020;
		carro.velocidadeAtual = 90;

		System.out.println(carro.gerarMensagemMulta(80));
	}

}
