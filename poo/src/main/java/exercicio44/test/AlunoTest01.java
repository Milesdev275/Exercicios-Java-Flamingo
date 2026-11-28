package exercicio44.test;

import exercicio44.dominio.Aluno;
import exercicio44.dominio.ComparadorAluno;

/** Execute o main para conferir a solução do exercício 44. */
public class AlunoTest01 {

	public static void main(String[] args) {
		Aluno aluno1 = new Aluno();
		aluno1.nome = "Ana";
		aluno1.nota1 = 7;
		aluno1.nota2 = 8;

		Aluno aluno2 = new Aluno();
		aluno2.nome = "Bruno";
		aluno2.nota1 = 9;
		aluno2.nota2 = 10;

		ComparadorAluno comparador = new ComparadorAluno();

		Aluno melhorAluno = comparador.retornarAlunoComMaiorMedia(aluno1, aluno2);

		System.out.println("Aluno com maior média: " + melhorAluno.nome);
	}

}
