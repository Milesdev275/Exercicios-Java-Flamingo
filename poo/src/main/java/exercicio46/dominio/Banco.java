package exercicio46.dominio;

/** Exercício 46: Transferir dinheiro entre contas. */
public class Banco {

	public void transferir(ContaBancaria origem, ContaBancaria destino, double valor) {
		if (origem.saldo >= valor) {
			origem.saldo -= valor;

			destino.saldo += valor;
		} else {
			System.out.println("Saldo insuficiente");
		}
	}

}
