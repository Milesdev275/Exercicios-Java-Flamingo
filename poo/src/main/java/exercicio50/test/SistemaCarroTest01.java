package exercicio50.test;

import exercicio50.dominio.Carro;
import exercicio50.dominio.CadastroCarro;
import exercicio50.dominio.ImpressoraCarro;

/** Execute o main para conferir a solução do exercício 50. */
public class SistemaCarroTest01 {

	public static void main(String[] args) {
		Carro carro1 = new Carro();

		Carro carro2 = new Carro();

		CadastroCarro cadastro = new CadastroCarro();
		cadastro.cadastrar(carro1, "Gol", "Hatch", 2015, 90);
		cadastro.cadastrar(carro2, "Onix", "Hatch", 2020, 80);

		ImpressoraCarro impressora = new ImpressoraCarro();

		int limiteDaVia = 80;

		impressora.imprimir(carro1, limiteDaVia);
		impressora.imprimir(carro2, limiteDaVia);
	}

}
