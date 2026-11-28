package exercicio09.test;

import exercicio09.dominio.Filme;

/** Execute o main para conferir a solução do exercício 9. */
public class FilmeTest01 {

	public static void main(String[] args) {
		Filme filme = new Filme();
		filme.titulo = "Aventura no Espaço";
		filme.genero = "Ficção científica";
		filme.duracaoMinutos = 130;
		filme.classificacaoIndicativa = 12;

		System.out.println("titulo: " + filme.titulo);
		System.out.println("genero: " + filme.genero);
		System.out.println("duracaoMinutos: " + filme.duracaoMinutos);
		System.out.println("classificacaoIndicativa: " + filme.classificacaoIndicativa);
	}

}
