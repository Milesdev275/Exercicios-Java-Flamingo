package exercicio01.test;

import exercicio01.dominio.Estudante;

/** Execute o main para conferir a solução do exercício 1. */
public class EstudanteTest01 {

	public static void main(String[] args) {
		Estudante estudante = new Estudante();
		estudante.nome = "Ana";
		estudante.idade = 20;
		estudante.sexo = 'F';

		System.out.println("nome: " + estudante.nome);
		System.out.println("idade: " + estudante.idade);
		System.out.println("sexo: " + estudante.sexo);
	}

}
