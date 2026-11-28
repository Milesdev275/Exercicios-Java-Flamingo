package exercicio10.test;

import exercicio10.dominio.Aluno;

/** Execute o main para conferir a solução do exercício 10. */
public class AlunoTest01 {

	public static void main(String[] args) {
		Aluno aluno = new Aluno();
		aluno.nome = "Ana";
		aluno.nota1 = 8;
		aluno.nota2 = 6;

		System.out.println("nome: " + aluno.nome);
		System.out.println("nota1: " + aluno.nota1);
		System.out.println("nota2: " + aluno.nota2);
	}

}
