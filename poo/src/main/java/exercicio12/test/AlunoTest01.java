package exercicio12.test;

import exercicio12.dominio.Aluno;

/** Execute o main para conferir a solução do exercício 12. */
public class AlunoTest01 {

	public static void main(String[] args) {
		Aluno aluno = new Aluno();
		aluno.nome = "Ana";
		aluno.nota1 = 8;
		aluno.nota2 = 6;

		System.out.println("Aprovado? " + aluno.isAprovado());
	}

}
