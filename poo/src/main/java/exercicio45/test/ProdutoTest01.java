package exercicio45.test;

import exercicio45.dominio.Produto;
import exercicio45.dominio.ComparadorProduto;

/** Execute o main para conferir a solução do exercício 45. */
public class ProdutoTest01 {

	public static void main(String[] args) {
		Produto produto1 = new Produto();
		produto1.nome = "Caderno";
		produto1.preco = 25;
		produto1.quantidade = 1;

		Produto produto2 = new Produto();
		produto2.nome = "Mochila";
		produto2.preco = 150;
		produto2.quantidade = 1;

		ComparadorProduto comparador = new ComparadorProduto();

		Produto maisCaro = comparador.retornarProdutoMaisCaro(produto1, produto2);

		System.out.println("Produto mais caro: " + maisCaro.nome);
	}

}
