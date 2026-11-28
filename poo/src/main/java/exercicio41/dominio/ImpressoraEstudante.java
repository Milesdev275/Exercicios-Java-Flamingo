package exercicio41.dominio;

/** Exercício 41: Cadastrar estudante. */
public class ImpressoraEstudante {

	public void imprime(Estudante estudante) {
		System.out.println("nome: " + estudante.nome);
		System.out.println("idade: " + estudante.idade);
		System.out.println("sexo: " + estudante.sexo);
	}

}
