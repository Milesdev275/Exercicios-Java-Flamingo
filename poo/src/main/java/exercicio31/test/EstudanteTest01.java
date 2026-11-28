package exercicio31.test;

import exercicio31.dominio.Estudante;
import exercicio31.dominio.ImpressoraEstudante;

/** Execute o main para conferir a solução do exercício 31. */
public class EstudanteTest01 {

	public static void main(String[] args) {
		Estudante estudante1 = new Estudante();
		estudante1.nome = "Ana";
		estudante1.idade = 20;
		estudante1.sexo = 'F';

		Estudante estudante2 = new Estudante();
		estudante2.nome = "Bruno";
		estudante2.idade = 22;
		estudante2.sexo = 'M';

		ImpressoraEstudante impressora = new ImpressoraEstudante();
		impressora.imprime(estudante1);
		impressora.imprime(estudante2);
	}

}
