package exercicio21.test;

import exercicio21.dominio.Produto;

/** Execute o main para conferir a solução do exercício 21. */
public class ProdutoTest01 {

	public static void main(String[] args) {
		Produto produto = new Produto();
		produto.nome = "Camiseta";
		produto.preco = 100;
		produto.quantidade = 1;

		System.out.println("Preço com desconto: R$ " + produto.aplicarDesconto(10));
	}

}
