package exercicio33.dominio;

/** Exercício 33: Imprimir dados do produto. */
public class ImpressoraProduto {

	public void imprime(Produto produto) {
		System.out.println("nome: " + produto.nome);
		System.out.println("preco: " + produto.preco);
		System.out.println("quantidade: " + produto.quantidade);
		System.out.println("Valor total: R$ " + produto.calcularValorTotal());
	}

}
