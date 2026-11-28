package exercicio17.dominio;

/** Exercício 17: Conta bancária com saldo positivo. */
public class ContaBancaria {

	public String titular;
	public String numeroConta;
	public double saldo;

	public boolean temSaldo() {
		return saldo > 0;
	}

}
