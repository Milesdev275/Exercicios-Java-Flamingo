package exercicio05.test;

import exercicio05.dominio.Livro;

/** Execute o main para conferir a solução do exercício 5. */
public class LivroTest01 {

	public static void main(String[] args) {
		Livro livro1 = new Livro();
		livro1.titulo = "Dom Casmurro";
		livro1.autor = "Machado de Assis";
		livro1.numeroPaginas = 256;
		livro1.preco = 35;

		Livro livro2 = new Livro();
		livro2.titulo = "O Cortiço";
		livro2.autor = "Aluísio Azevedo";
		livro2.numeroPaginas = 320;
		livro2.preco = 40;

		System.out.println("titulo: " + livro1.titulo);
		System.out.println("autor: " + livro1.autor);
		System.out.println("numeroPaginas: " + livro1.numeroPaginas);
		System.out.println("preco: " + livro1.preco);
		System.out.println("titulo: " + livro2.titulo);
		System.out.println("autor: " + livro2.autor);
		System.out.println("numeroPaginas: " + livro2.numeroPaginas);
		System.out.println("preco: " + livro2.preco);
	}

}
