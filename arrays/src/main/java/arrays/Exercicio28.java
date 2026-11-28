package arrays;

/** Exibir um relatório com o nome, a nota e a situação de cada aluno. */
public class Exercicio28 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        String[] alunos = dados.textos("Aluno", 4);
        double[] notas = dados.decimais("Nota na mesma ordem", alunos.length);
        for (int i = 0; i < alunos.length; i++) {
            String situacao = notas[i] >= 7 ? "Aprovado" : "Reprovado";
            System.out.printf("%s | %.2f | %s%n", alunos[i], notas[i], situacao);
        }
    }
}
