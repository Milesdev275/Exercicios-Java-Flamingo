package exercicio36.dominio;

/** Exercício 36: Depositar na conta. */
public class ContaBancaria {

	public String titular;
	public String numeroConta;
	public double saldo;

	public void depositar(double valor) {
		saldo += valor;
	}

}
