package exercicio20.test;

import exercicio20.dominio.Celular;

/** Execute o main para conferir a solução do exercício 20. */
public class CelularTest01 {

	public static void main(String[] args) {
		Celular celular1 = new Celular();
		celular1.marca = "Samsung";
		celular1.modelo = "S25";
		celular1.preco = 4000;

		Celular celular2 = new Celular();
		celular2.marca = "Motorola";
		celular2.modelo = "G";
		celular2.preco = 1500;

		System.out.println(celular1.modelo + " é premium? " + celular1.isPremium());
		System.out.println(celular2.modelo + " é premium? " + celular2.isPremium());
	}

}
