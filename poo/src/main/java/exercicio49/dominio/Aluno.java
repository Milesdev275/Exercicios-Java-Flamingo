package exercicio49.dominio;

/** Exercício 49: Atualizar situação do aluno. */
public class Aluno {

	public String nome;
	public double nota1;
	public double nota2;

	public double calcularMedia() {
		return (nota1 + nota2) / 2;
	}

	public String getSituacao() {
		double media = calcularMedia();

		if (media >= 7) {
			return "Aprovado";
		}

		if (media >= 5) {
			return "Recuperação";
		}

		return "Reprovado";
	}

}
