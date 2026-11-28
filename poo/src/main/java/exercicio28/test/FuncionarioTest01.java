package exercicio28.test;

import exercicio28.dominio.Funcionario;

/** Execute o main para conferir a solução do exercício 28. */
public class FuncionarioTest01 {

	public static void main(String[] args) {
		Funcionario funcionario = new Funcionario();
		funcionario.nome = "Ana";
		funcionario.salario = 3000;

		System.out.println("Bônus: R$ " + funcionario.calcularBonus(10));
	}

}
