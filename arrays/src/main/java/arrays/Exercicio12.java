package arrays;

/** Mostrar a posição da primeira ocorrência de um número. */
public class Exercicio12 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        int[] valores = dados.inteiros("Número", 5);
        int procurado = dados.inteiro("Número procurado");
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] == procurado) {
                System.out.println("Posição: " + (i + 1));
                return;
            }
        }
        System.out.println("Número não encontrado.");
    }
}
