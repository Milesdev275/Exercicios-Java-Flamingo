package exercicio17.test;

import exercicio17.dominio.ContaBancaria;

/** Execute o main para conferir a solução do exercício 17. */
public class ContaBancariaTest01 {

	public static void main(String[] args) {
		ContaBancaria conta = new ContaBancaria();
		conta.titular = "Ana";
		conta.numeroConta = "001";
		conta.saldo = 100;

		System.out.println("Tem saldo? " + conta.temSaldo());
	}

}
