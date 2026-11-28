package arrays;

/** Somar apenas os elementos ímpares. */
public class Exercicio25 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 6);
        long soma = 0;
        for (int valor : valores) {
            if (valor % 2 != 0) {
                soma += valor;
            }
        }
        System.out.println(soma);
    }
}
