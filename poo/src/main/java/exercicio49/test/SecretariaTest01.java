package exercicio49.test;

import exercicio49.dominio.Aluno;
import exercicio49.dominio.Secretaria;

/** Execute o main para conferir a solução do exercício 49. */
public class SecretariaTest01 {

	public static void main(String[] args) {
		Aluno aluno = new Aluno();
		aluno.nome = "Ana";
		aluno.nota1 = 4;
		aluno.nota2 = 5;

		System.out.println("Situação antes: " + aluno.getSituacao());

		Secretaria secretaria = new Secretaria();
		secretaria.atualizarAluno(aluno, 8, 10);

		System.out.println("Situação depois: " + aluno.getSituacao());
	}

}
