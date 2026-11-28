package arrays;

/** Calcular a soma dos valores de um vetor. */
public class Exercicio03 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 5);
        long soma = 0;
        for (int valor : valores) {
            soma += valor;
        }
        System.out.println("Soma: " + soma);
    }
}
