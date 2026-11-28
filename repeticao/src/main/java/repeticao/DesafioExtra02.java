package repeticao;

/** Verificar se um inteiro é primo. */
public class DesafioExtra02 {
    public static void main(String[] args) {
        int numero = new Entrada().inteiro("Inteiro");
        boolean primo = numero >= 2;
        for (int divisor = 2; primo && divisor <= numero / divisor; divisor++) {
            primo = numero % divisor != 0;
        }
        System.out.println(primo ? "É primo." : "Não é primo.");
    }
}
