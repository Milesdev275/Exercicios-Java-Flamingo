package exercicio42.dominio;

/** Exercício 42: Cadastrar carro. */
public class ImpressoraCarro {

	public void imprime(Carro carro) {
		System.out.println("nome: " + carro.nome);
		System.out.println("modelo: " + carro.modelo);
		System.out.println("ano: " + carro.ano);
		System.out.println("velocidadeAtual: " + carro.velocidadeAtual);
	}

}
