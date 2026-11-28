package arrays;

/** Contar os nomes iniciados pela letra A. */
public class Exercicio27 {
    public static void main(String[] args) {
        String[] nomes = new Dados().textos("Nome", 5);
        int quantidade = 0;
        for (String nome : nomes) {
            if (nome.regionMatches(true, 0, "A", 0, 1)) {
                quantidade++;
            }
        }
        System.out.println("Nomes iniciados por A: " + quantidade);
    }
}
