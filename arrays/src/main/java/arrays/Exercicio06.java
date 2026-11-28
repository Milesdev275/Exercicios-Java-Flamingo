package arrays;

/** Encontrar o menor número em um vetor. */
public class Exercicio06 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 5);
        int menor = valores[0];
        for (int valor : valores) {
            menor = Math.min(menor, valor);
        }
        System.out.println("Menor: " + menor);
    }
}
