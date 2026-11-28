package arrays;

/** Calcular a média de quatro notas. */
public class Exercicio04 {
    public static void main(String[] args) {
        double[] notas = new Dados().decimais("Nota", 4);
        System.out.printf("Média: %.2f%n", Dados.media(notas));
    }
}
