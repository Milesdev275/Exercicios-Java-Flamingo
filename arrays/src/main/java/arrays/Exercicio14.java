package arrays;

/** Percorrer o vetor em ordem inversa. */
public class Exercicio14 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 5);
        for (int i = valores.length - 1; i >= 0; i--) {
            System.out.println(valores[i]);
        }
    }
}
