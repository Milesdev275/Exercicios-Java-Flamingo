package arrays;

/** Exibir um boletim com nomes, notas e médias. */
public class Exercicio38 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        String[] alunos = dados.textos("Aluno", 3);
        double[][] notas = new double[alunos.length][];
        for (int i = 0; i < alunos.length; i++) {
            notas[i] = dados.decimais(alunos[i] + ", nota", 3);
        }
        for (int i = 0; i < alunos.length; i++) {
            System.out.printf("%s | %s | média %.2f%n",
                    alunos[i], java.util.Arrays.toString(notas[i]), Dados.media(notas[i]));
        }
    }
}
