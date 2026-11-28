package arrays;

/** Comparar os valores e a ordem de dois vetores. */
public class Exercicio22 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        int[] primeiro = dados.inteiros("Primeiro vetor", 5);
        int[] segundo = dados.inteiros("Segundo vetor", 5);
        boolean iguais = java.util.Arrays.equals(primeiro, segundo);
        System.out.println(iguais ? "Vetores iguais." : "Vetores diferentes.");
    }
}
