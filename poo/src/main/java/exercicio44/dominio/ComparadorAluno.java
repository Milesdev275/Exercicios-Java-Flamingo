package exercicio44.dominio;

/** Exercício 44: Comparar dois alunos. */
public class ComparadorAluno {

	// Em caso de empate, retorna o primeiro aluno.
	public Aluno retornarAlunoComMaiorMedia(Aluno aluno1, Aluno aluno2) {
		if (aluno1.calcularMedia() >= aluno2.calcularMedia()) {
			return aluno1;
		}

		return aluno2;
	}

}
