package exercicio36.test;

import exercicio36.dominio.ContaBancaria;

/** Execute o main para conferir a solução do exercício 36. */
public class ContaBancariaTest01 {

	public static void main(String[] args) {
		ContaBancaria conta = new ContaBancaria();
		conta.titular = "Ana";
		conta.numeroConta = "001";
		conta.saldo = 500;

		System.out.println("Saldo antes: R$ " + conta.saldo);

		conta.depositar(200);

		System.out.println("Saldo depois: R$ " + conta.saldo);
	}

}
