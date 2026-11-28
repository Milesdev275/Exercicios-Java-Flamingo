package exercicio14.test;

import exercicio14.dominio.Produto;

/** Execute o main para conferir a solução do exercício 14. */
public class ProdutoTest01 {

	public static void main(String[] args) {
		Produto produto = new Produto();
		produto.nome = "Caderno";
		produto.preco = 25;
		produto.quantidade = 10;

		System.out.println("Valor total em estoque: R$ " + produto.calcularValorTotal());
	}

}
