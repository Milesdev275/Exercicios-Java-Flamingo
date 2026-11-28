package exercicio30.test;

import exercicio30.dominio.Produto;

/** Execute o main para conferir a solução do exercício 30. */
public class ProdutoTest01 {

	public static void main(String[] args) {
		Produto produto = new Produto();
		produto.nome = "Caderno";
		produto.preco = 25;
		produto.quantidade = 4;

		System.out.println("Estoque baixo? " + produto.estoqueBaixo(5));
	}

}
