package exercicio34.test;

import exercicio34.dominio.Aluno;

/** Execute o main para conferir a solução do exercício 34. */
public class AlunoTest01 {

	public static void main(String[] args) {
		Aluno aluno = new Aluno();
		aluno.nome = "Ana";
		aluno.nota1 = 6;
		aluno.nota2 = 5;
		aluno.imprimirSituacao();
	}

}
