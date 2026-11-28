package exercicio11.test;

import exercicio11.dominio.Aluno;

/** Execute o main para conferir a solução do exercício 11. */
public class AlunoTest01 {

	public static void main(String[] args) {
		Aluno aluno = new Aluno();
		aluno.nome = "Ana";
		aluno.nota1 = 8;
		aluno.nota2 = 6;

		System.out.println("Média: " + aluno.calcularMedia());
	}

}
