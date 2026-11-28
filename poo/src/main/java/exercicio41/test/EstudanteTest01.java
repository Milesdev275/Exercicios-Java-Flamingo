package exercicio41.test;

import exercicio41.dominio.Estudante;
import exercicio41.dominio.CadastroEstudante;
import exercicio41.dominio.ImpressoraEstudante;

/** Execute o main para conferir a solução do exercício 41. */
public class EstudanteTest01 {

	public static void main(String[] args) {
		Estudante estudante1 = new Estudante();

		Estudante estudante2 = new Estudante();

		CadastroEstudante cadastro = new CadastroEstudante();
		cadastro.cadastrar(estudante1, "Ana", 20, 'F');
		cadastro.cadastrar(estudante2, "Bruno", 22, 'M');

		ImpressoraEstudante impressora = new ImpressoraEstudante();
		impressora.imprime(estudante1);
		impressora.imprime(estudante2);
	}

}
