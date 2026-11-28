package exercicio15.test;

import exercicio15.dominio.Produto;

/** Execute o main para conferir a solução do exercício 15. */
public class ProdutoTest01 {

	public static void main(String[] args) {
		Produto produto1 = new Produto();
		produto1.nome = "Notebook";
		produto1.preco = 1000;
		produto1.quantidade = 1;

		Produto produto2 = new Produto();
		produto2.nome = "Mouse";
		produto2.preco = 80;
		produto2.quantidade = 1;

		System.out.println(produto1.nome + ": " + produto1.verificarCategoria());
		System.out.println(produto2.nome + ": " + produto2.verificarCategoria());
	}

}
