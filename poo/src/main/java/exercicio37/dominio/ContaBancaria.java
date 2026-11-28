package exercicio37.dominio;

/** Exercício 37: Sacar da conta. */
public class ContaBancaria {

	public String titular;
	public String numeroConta;
	public double saldo;

	public void sacar(double valor) {
		if (valor <= saldo) {
			saldo -= valor;
		} else {
			System.out.println("Saldo insuficiente");
		}
	}

}
