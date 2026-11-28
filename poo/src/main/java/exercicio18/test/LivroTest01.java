package exercicio18.test;

import exercicio18.dominio.Livro;

/** Execute o main para conferir a solução do exercício 18. */
public class LivroTest01 {

	public static void main(String[] args) {
		Livro livro1 = new Livro();
		livro1.titulo = "Livro A";
		livro1.numeroPaginas = 301;

		Livro livro2 = new Livro();
		livro2.titulo = "Livro B";
		livro2.numeroPaginas = 300;

		System.out.println(livro1.titulo + ": " + livro1.verificarTamanho());
		System.out.println(livro2.titulo + ": " + livro2.verificarTamanho());
	}

}
