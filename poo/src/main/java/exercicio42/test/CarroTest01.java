package exercicio42.test;

import exercicio42.dominio.Carro;
import exercicio42.dominio.CadastroCarro;
import exercicio42.dominio.ImpressoraCarro;

/** Execute o main para conferir a solução do exercício 42. */
public class CarroTest01 {

	public static void main(String[] args) {
		Carro carro1 = new Carro();

		Carro carro2 = new Carro();

		CadastroCarro cadastro = new CadastroCarro();
		cadastro.cadastrar(carro1, "Gol", "Hatch", 2015, 90);
		cadastro.cadastrar(carro2, "Onix", "Hatch", 2020, 80);

		ImpressoraCarro impressora = new ImpressoraCarro();
		impressora.imprime(carro1);
		impressora.imprime(carro2);
	}

}
