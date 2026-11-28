package exercicio33.test;

import exercicio33.dominio.Produto;
import exercicio33.dominio.ImpressoraProduto;

/** Execute o main para conferir a solução do exercício 33. */
public class ProdutoTest01 {

	public static void main(String[] args) {
		Produto produto1 = new Produto();
		produto1.nome = "Caderno";
		produto1.preco = 25;
		produto1.quantidade = 10;

		Produto produto2 = new Produto();
		produto2.nome = "Caneta";
		produto2.preco = 3;
		produto2.quantidade = 20;

		ImpressoraProduto impressora = new ImpressoraProduto();
		impressora.imprime(produto1);
		impressora.imprime(produto2);
	}

}
