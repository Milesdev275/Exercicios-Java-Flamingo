package exercicio08.test;

import exercicio08.dominio.Animal;

/** Execute o main para conferir a solução do exercício 8. */
public class AnimalTest01 {

	public static void main(String[] args) {
		Animal animal1 = new Animal();
		animal1.nome = "Rex";
		animal1.especie = "Cachorro";
		animal1.idade = 3;

		Animal animal2 = new Animal();
		animal2.nome = "Mia";
		animal2.especie = "Gato";
		animal2.idade = 2;

		System.out.println("nome: " + animal1.nome);
		System.out.println("especie: " + animal1.especie);
		System.out.println("idade: " + animal1.idade);
		System.out.println("nome: " + animal2.nome);
		System.out.println("especie: " + animal2.especie);
		System.out.println("idade: " + animal2.idade);
	}

}
