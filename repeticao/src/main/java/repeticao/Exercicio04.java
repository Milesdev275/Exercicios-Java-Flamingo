package repeticao;

/** Somar os números de 1 a 100. */
public class Exercicio04 {
    public static void main(String[] args) {
        int soma = 0;
        for (int numero = 1; numero <= 100; numero++) {
            soma += numero;
        }
        System.out.println(soma);
    }
}
