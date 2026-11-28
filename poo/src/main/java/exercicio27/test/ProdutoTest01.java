package exercicio27.test;

import exercicio27.dominio.Produto;

/** Execute o main para conferir a solução do exercício 27. */
public class ProdutoTest01 {

	public static void main(String[] args) {
		Produto produto = new Produto();
		produto.nome = "Camiseta";
		produto.preco = 100;
		produto.quantidade = 1;

		System.out.println("Valor final: R$ " + produto.calcularFrete(15));
	}

}
