package arrays;

/** Armazenar e mostrar seis idades. */
public class Exercicio02 {
    public static void main(String[] args) {
        int[] idades = new Dados().inteiros("Idade", 6);
        for (int idade : idades) {
            System.out.println(idade + " anos");
        }
    }
}
