package exercicio26.test;

import exercicio26.dominio.ContaBancaria;

/** Execute o main para conferir a solução do exercício 26. */
public class ContaBancariaTest01 {

	public static void main(String[] args) {
		ContaBancaria conta = new ContaBancaria();
		conta.titular = "Ana";
		conta.numeroConta = "001";
		conta.saldo = 500;

		System.out.println("Pode sacar R$ 200? " + conta.podeSacar(200));
		System.out.println("Pode sacar R$ 500? " + conta.podeSacar(500));
		System.out.println("Pode sacar R$ 600? " + conta.podeSacar(600));
	}

}
