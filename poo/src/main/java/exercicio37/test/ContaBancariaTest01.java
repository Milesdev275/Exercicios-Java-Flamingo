package exercicio37.test;

import exercicio37.dominio.ContaBancaria;

/** Execute o main para conferir a solução do exercício 37. */
public class ContaBancariaTest01 {

	public static void main(String[] args) {
		ContaBancaria conta = new ContaBancaria();
		conta.titular = "Ana";
		conta.numeroConta = "001";
		conta.saldo = 500;
		conta.sacar(200);

		System.out.println("Saldo após saque válido: R$ " + conta.saldo);

		conta.sacar(400);

		System.out.println("Saldo após tentativa inválida: R$ " + conta.saldo);
	}

}
