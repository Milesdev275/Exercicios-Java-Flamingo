package exercicio50.dominio;

/** Exercício 50: Sistema completo simples. */
public class ImpressoraCarro {

	public void imprimir(Carro carro, int limiteDaVia) {
		System.out.println("nome: " + carro.nome);
		System.out.println("modelo: " + carro.modelo);
		System.out.println("ano: " + carro.ano);
		System.out.println("velocidadeAtual: " + carro.velocidadeAtual);
		System.out.println(carro.gerarMensagemMulta(limiteDaVia));
	}

}
