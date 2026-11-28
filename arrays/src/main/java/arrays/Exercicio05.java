package arrays;

/** Encontrar o maior número em um vetor. */
public class Exercicio05 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 5);
        int maior = valores[0];
        for (int valor : valores) {
            maior = Math.max(maior, valor);
        }
        System.out.println("Maior: " + maior);
    }
}
