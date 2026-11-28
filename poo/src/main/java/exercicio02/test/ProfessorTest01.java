package exercicio02.test;

import exercicio02.dominio.Professor;

/** Execute o main para conferir a solução do exercício 2. */
public class ProfessorTest01 {

	public static void main(String[] args) {
		Professor professor = new Professor();
		professor.nome = "Carlos";
		professor.idade = 40;
		professor.disciplina = "Java";
		professor.salario = 5000;

		System.out.println("nome: " + professor.nome);
		System.out.println("idade: " + professor.idade);
		System.out.println("disciplina: " + professor.disciplina);
		System.out.println("salario: " + professor.salario);
	}

}
