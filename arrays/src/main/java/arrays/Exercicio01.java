package arrays;

/** Armazenar e mostrar cinco nomes. */
public class Exercicio01 {
    public static void main(String[] args) {
        String[] nomes = new Dados().textos("Nome", 5);
        for (String nome : nomes) {
            System.out.println(nome);
        }
    }
}
