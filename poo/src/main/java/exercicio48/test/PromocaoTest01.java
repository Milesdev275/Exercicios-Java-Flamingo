package exercicio48.test;

import exercicio48.dominio.Produto;
import exercicio48.dominio.Promocao;

/** Execute o main para conferir a solução do exercício 48. */
public class PromocaoTest01 {

	public static void main(String[] args) {
		Produto produto = new Produto();
		produto.nome = "Camiseta";
		produto.preco = 100;
		produto.quantidade = 1;

		System.out.println("Preço antes: R$ " + produto.preco);

		Promocao promocao = new Promocao();
		promocao.aplicarDesconto(produto, 10);

		System.out.println("Preço depois: R$ " + produto.preco);
	}

}
