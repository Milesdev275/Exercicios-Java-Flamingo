package exercicio46.test;

import exercicio46.dominio.ContaBancaria;
import exercicio46.dominio.Banco;

/** Execute o main para conferir a solução do exercício 46. */
public class BancoTest01 {

	public static void main(String[] args) {
		ContaBancaria origem = new ContaBancaria();
		origem.titular = "Ana";
		origem.numeroConta = "001";
		origem.saldo = 1000;

		ContaBancaria destino = new ContaBancaria();
		destino.titular = "Bruno";
		destino.numeroConta = "002";
		destino.saldo = 200;

		Banco banco = new Banco();
		banco.transferir(origem, destino, 300);

		System.out.println("Saldo da origem: R$ " + origem.saldo);
		System.out.println("Saldo do destino: R$ " + destino.saldo);

		// A tentativa sem saldo não altera nenhuma das contas.
		banco.transferir(origem, destino, 800);

		System.out.println("Origem após tentativa: R$ " + origem.saldo);
		System.out.println("Destino após tentativa: R$ " + destino.saldo);
	}

}
