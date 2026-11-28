package arrays;

/** Contar quantas vezes um número aparece em um vetor. */
public class Exercicio13 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        int[] valores = dados.inteiros("Número", 6);
        int procurado = dados.inteiro("Número procurado");
        int frequencia = 0;
        for (int valor : valores) {
            if (valor == procurado) {
                frequencia++;
            }
        }
        System.out.println("Ocorrências: " + frequencia);
    }
}
