package arrays;

/** Verificar se existe um valor repetido. */
public class Exercicio20 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 5);
        for (int i = 0; i < valores.length; i++) {
            for (int j = i + 1; j < valores.length; j++) {
                if (valores[i] == valores[j]) {
                    System.out.println("Valor repetido: " + valores[i]);
                    return;
                }
            }
        }
        System.out.println("Sem valores repetidos.");
    }
}
