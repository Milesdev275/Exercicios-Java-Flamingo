package arrays;

/** Mostrar os nomes que têm mais de cinco letras. */
public class Exercicio26 {
    public static void main(String[] args) {
        String[] nomes = new Dados().textos("Nome", 5);
        for (String nome : nomes) {
            if (nome.codePoints().filter(Character::isLetter).count() > 5) {
                System.out.println(nome);
            }
        }
    }
}
