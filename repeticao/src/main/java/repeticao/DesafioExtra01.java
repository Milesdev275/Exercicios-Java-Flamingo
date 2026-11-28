package repeticao;

/** Calcular o fatorial de um inteiro entre 0 e 20. */
public class DesafioExtra01 {
    public static void main(String[] args) {
        int numero = new Entrada().inteiro("Inteiro entre 0 e 20");
        if (numero < 0 || numero > 20) {
            System.out.println("Valor fora do intervalo.");
            return;
        }
        long fatorial = 1;
        for (int fator = 2; fator <= numero; fator++) {
            fatorial *= fator;
        }
        System.out.println(fatorial);
    }
}
