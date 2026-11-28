package arrays;

/** Somar dois vetores elemento a elemento. */
public class Exercicio21 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        int[] primeiro = dados.inteiros("Primeiro vetor", 5);
        int[] segundo = dados.inteiros("Segundo vetor", 5);
        long[] soma = new long[primeiro.length];
        for (int i = 0; i < soma.length; i++) {
            soma[i] = (long) primeiro[i] + segundo[i];
        }
        System.out.println(java.util.Arrays.toString(soma));
    }
}
