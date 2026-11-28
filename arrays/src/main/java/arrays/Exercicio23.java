package arrays;

/** Multiplicar todos os elementos por um fator informado. */
public class Exercicio23 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        int[] valores = dados.inteiros("Número", 5);
        int fator = dados.inteiro("Fator");
        for (int valor : valores) {
            System.out.println((long) valor * fator);
        }
    }
}
