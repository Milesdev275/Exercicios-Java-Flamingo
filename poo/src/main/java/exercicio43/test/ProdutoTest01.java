package exercicio43.test;

import exercicio43.dominio.Produto;
import exercicio43.dominio.CadastroProduto;
import exercicio43.dominio.ImpressoraProduto;

/** Execute o main para conferir a solução do exercício 43. */
public class ProdutoTest01 {

	public static void main(String[] args) {
		Produto produto1 = new Produto();

		Produto produto2 = new Produto();

		CadastroProduto cadastro = new CadastroProduto();
		cadastro.cadastrar(produto1, "Caderno", 25, 10);
		cadastro.cadastrar(produto2, "Caneta", 3, 20);

		ImpressoraProduto impressora = new ImpressoraProduto();
		impressora.imprime(produto1);
		impressora.imprime(produto2);
	}

}
