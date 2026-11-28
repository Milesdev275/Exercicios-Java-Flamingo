package exercicio40.dominio;

/** Exercício 40: Atualizar nota do aluno. */
public class Aluno {

	public String nome;
	public double nota1;
	public double nota2;

	public double calcularMedia() {
		return (nota1 + nota2) / 2;
	}

	public void atualizarNotas(double novaNota1, double novaNota2) {
		nota1 = novaNota1;
		nota2 = novaNota2;
	}

}
