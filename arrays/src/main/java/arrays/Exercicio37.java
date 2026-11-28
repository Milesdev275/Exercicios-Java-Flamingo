package arrays;

/** Calcular a média das três notas de cada aluno. */
public class Exercicio37 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        double[][] notas = new double[3][];
        for (int aluno = 0; aluno < notas.length; aluno++) {
            notas[aluno] = dados.decimais("Aluno " + (aluno + 1) + ", nota", 3);
        }
        for (int aluno = 0; aluno < notas.length; aluno++) {
            System.out.printf("Aluno %d: %.2f%n", aluno + 1, Dados.media(notas[aluno]));
        }
    }
}
