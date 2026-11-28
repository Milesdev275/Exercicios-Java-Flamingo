package arrays;

/** Mostrar o dobro dos valores sem alterar o vetor. */
public class Exercicio15 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 5);
        for (int valor : valores) {
            System.out.println(2L * valor);
        }
    }
}
