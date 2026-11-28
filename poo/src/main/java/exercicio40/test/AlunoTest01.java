package exercicio40.test;

import exercicio40.dominio.Aluno;

/** Execute o main para conferir a solução do exercício 40. */
public class AlunoTest01 {

	public static void main(String[] args) {
		Aluno aluno = new Aluno();
		aluno.nome = "Ana";
		aluno.nota1 = 4;
		aluno.nota2 = 5;

		System.out.println("Média antiga: " + aluno.calcularMedia());

		aluno.atualizarNotas(8, 10);

		System.out.println("Nova média: " + aluno.calcularMedia());
	}

}
