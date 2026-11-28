package arrays;

/** Criar um segundo vetor com os valores dobrados. */
public class Exercicio16 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 5);
        long[] dobros = new long[valores.length];
        for (int i = 0; i < valores.length; i++) {
            dobros[i] = 2L * valores[i];
        }
        System.out.println(java.util.Arrays.toString(dobros));
    }
}
