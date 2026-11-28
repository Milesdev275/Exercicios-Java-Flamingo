package arrays;

/** Encontrar a maior e a menor nota da turma. */
public class Exercicio18 {
    public static void main(String[] args) {
        double[] notas = new Dados().decimais("Nota", 5);
        double maior = notas[0];
        double menor = notas[0];
        for (double nota : notas) {
            maior = Math.max(maior, nota);
            menor = Math.min(menor, nota);
        }
        System.out.printf("Maior: %.2f | Menor: %.2f%n", maior, menor);
    }
}
