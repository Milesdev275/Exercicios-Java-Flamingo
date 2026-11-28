package arrays;

/** Contar os elementos ímpares de um vetor. */
public class Exercicio08 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 6);
        int quantidade = 0;
        for (int valor : valores) {
            if (valor % 2 != 0) {
                quantidade++;
            }
        }
        System.out.println("Ímpares: " + quantidade);
    }
}
