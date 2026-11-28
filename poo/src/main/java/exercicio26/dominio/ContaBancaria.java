package exercicio26.dominio;

/** Exercício 26: Verificar limite de saque. */
public class ContaBancaria {

	public String titular;
	public String numeroConta;
	public double saldo;

	public boolean podeSacar(double valorSaque) {
		return valorSaque <= saldo;
	}

}
