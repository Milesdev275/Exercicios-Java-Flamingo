package arrays;

/** Contar os elementos pares de um vetor. */
public class Exercicio07 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 6);
        int quantidade = 0;
        for (int valor : valores) {
            if (valor % 2 == 0) {
                quantidade++;
            }
        }
        System.out.println("Pares: " + quantidade);
    }
}
