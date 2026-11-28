package arrays;

/** Mostrar as notas estritamente maiores que a média. */
public class Exercicio10 {
    public static void main(String[] args) {
        double[] notas = new Dados().decimais("Nota", 5);
        double media = Dados.media(notas);
        System.out.printf("Média: %.2f%n", media);
        System.out.println("Notas acima da média:");
        for (double nota : notas) {
            if (nota > media) {
                System.out.println(nota);
            }
        }
    }
}
