package exercicio22.test;

import exercicio22.dominio.Produto;

/** Execute o main para conferir a solução do exercício 22. */
public class ProdutoTest01 {

	public static void main(String[] args) {
		Produto produto = new Produto();
		produto.nome = "Camiseta";
		produto.preco = 100;
		produto.quantidade = 1;

		System.out.println("Preço com aumento: R$ " + produto.aumentarPreco(20));
	}

}
