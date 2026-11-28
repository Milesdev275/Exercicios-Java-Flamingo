package arrays;

/** Separar a contagem de valores positivos, negativos e zeros. */
public class Exercicio09 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 6);
        int positivos = 0;
        int negativos = 0;
        for (int valor : valores) {
            if (valor > 0) {
                positivos++;
            } else if (valor < 0) {
                negativos++;
            }
        }
        System.out.printf("Positivos: %d | Negativos: %d | Zeros: %d%n",
                positivos, negativos, valores.length - positivos - negativos);
    }
}
