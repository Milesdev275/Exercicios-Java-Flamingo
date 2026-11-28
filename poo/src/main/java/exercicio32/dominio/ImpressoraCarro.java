package exercicio32.dominio;

/** Exercício 32: Imprimir dados do carro. */
public class ImpressoraCarro {

	public void imprime(Carro carro) {
		System.out.println("nome: " + carro.nome);
		System.out.println("modelo: " + carro.modelo);
		System.out.println("ano: " + carro.ano);
		System.out.println("velocidadeAtual: " + carro.velocidadeAtual);
	}

}
