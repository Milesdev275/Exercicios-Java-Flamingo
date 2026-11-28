package arrays;

/** Contar aprovados e reprovados com nota de corte 7. */
public class Exercicio17 {
    public static void main(String[] args) {
        double[] notas = new Dados().decimais("Nota", 5);
        int aprovados = 0;
        for (double nota : notas) {
            if (nota >= 7) {
                aprovados++;
            }
        }
        System.out.printf("Aprovados: %d | Reprovados: %d%n", aprovados, notas.length - aprovados);
    }
}
