package exercicio29.test;

import exercicio29.dominio.Termometro;

/** Execute o main para conferir a solução do exercício 29. */
public class TermometroTest01 {

	public static void main(String[] args) {
		Termometro termometro = new Termometro();
		termometro.temperaturaAtual = 38.5;

		System.out.println("Passou do limite? " + termometro.passouDoLimite(37.5));
	}

}
