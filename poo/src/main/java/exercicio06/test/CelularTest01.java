package exercicio06.test;

import exercicio06.dominio.Celular;

/** Execute o main para conferir a solução do exercício 6. */
public class CelularTest01 {

	public static void main(String[] args) {
		Celular celular = new Celular();
		celular.marca = "Samsung";
		celular.modelo = "S25";
		celular.armazenamento = 256;
		celular.preco = 4500;

		System.out.println("Celular " + celular.marca + " " + celular.modelo + " com " + celular.armazenamento + "GB custa R$ " + celular.preco);
	}

}
