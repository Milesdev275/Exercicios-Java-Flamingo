package exercicio04.test;

import exercicio04.dominio.Produto;

/** Execute o main para conferir a solução do exercício 4. */
public class ProdutoTest01 {

	public static void main(String[] args) {
		Produto produto = new Produto();
		produto.nome = "Caderno";
		produto.preco = 25;
		produto.quantidade = 10;

		System.out.println("nome: " + produto.nome);
		System.out.println("preco: " + produto.preco);
		System.out.println("quantidade: " + produto.quantidade);
	}

}
