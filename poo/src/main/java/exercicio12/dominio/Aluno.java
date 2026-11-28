package exercicio12.dominio;

/** Exercício 12: Verificar aprovação. */
public class Aluno {

	public String nome;
	public double nota1;
	public double nota2;

	public double calcularMedia() {
		return (nota1 + nota2) / 2;
	}

	public boolean isAprovado() {
		return calcularMedia() >= 7;
	}

}
