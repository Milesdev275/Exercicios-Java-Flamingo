package exercicio19.test;

import exercicio19.dominio.Filme;

/** Execute o main para conferir a solução do exercício 19. */
public class FilmeTest01 {

	public static void main(String[] args) {
		Filme filme = new Filme();
		filme.titulo = "Aventura";
		filme.duracaoMinutos = 130;

		System.out.println("Filme longo? " + filme.isFilmeLongo());
	}

}
