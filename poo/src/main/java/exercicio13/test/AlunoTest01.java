package exercicio13.test;

import exercicio13.dominio.Aluno;

/** Execute o main para conferir a solução do exercício 13. */
public class AlunoTest01 {

	public static void main(String[] args) {
		Aluno aluno1 = new Aluno();
		aluno1.nome = "Ana";
		aluno1.nota1 = 8;
		aluno1.nota2 = 6;

		Aluno aluno2 = new Aluno();
		aluno2.nome = "Bruno";
		aluno2.nota1 = 5;
		aluno2.nota2 = 6;

		Aluno aluno3 = new Aluno();
		aluno3.nome = "Clara";
		aluno3.nota1 = 3;
		aluno3.nota2 = 4;

		System.out.println(aluno1.nome + ": " + aluno1.getSituacao());
		System.out.println(aluno2.nome + ": " + aluno2.getSituacao());
		System.out.println(aluno3.nome + ": " + aluno3.getSituacao());
	}

}
