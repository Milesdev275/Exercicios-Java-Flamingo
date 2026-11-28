package exercicio07.test;

import exercicio07.dominio.ContaBancaria;

/** Execute o main para conferir a solução do exercício 7. */
public class ContaBancariaTest01 {

	public static void main(String[] args) {
		ContaBancaria conta = new ContaBancaria();
		conta.titular = "Ana";
		conta.numeroConta = "001";
		conta.saldo = 1500;

		System.out.println("titular: " + conta.titular);
		System.out.println("numeroConta: " + conta.numeroConta);
		System.out.println("saldo: " + conta.saldo);
	}

}
