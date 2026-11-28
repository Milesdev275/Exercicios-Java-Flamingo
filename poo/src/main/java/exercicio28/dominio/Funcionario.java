package exercicio28.dominio;

/** Exercício 28: Verificar bônus do funcionário. */
public class Funcionario {

	public String nome;
	public double salario;

	public double calcularBonus(double porcentagemBonus) {
		return salario * porcentagemBonus / 100;
	}

}
