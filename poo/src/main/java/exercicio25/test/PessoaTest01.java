package exercicio25.test;

import exercicio25.dominio.Pessoa;

/** Execute o main para conferir a solução do exercício 25. */
public class PessoaTest01 {

	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa();
		pessoa.nome = "Ana";
		pessoa.idade = 18;

		System.out.println("Maior de idade? " + pessoa.isMaiorDeIdade(18));
	}

}
