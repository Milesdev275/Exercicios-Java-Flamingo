package repeticao;

/** Somar compras em uma caixa registradora até que o operador digite zero. */
public class Exercicio08 {
    public static void main(String[] args) {
        Entrada entrada = new Entrada();
        double total = 0;
        double preco;
        do {
            preco = entrada.decimal("Preço do item ou 0 para fechar");
            if (preco < 0) {
                System.out.println("Informe um preço não negativo.");
            } else {
                total += preco;
            }
        } while (preco != 0);
        System.out.printf("Total R$ %.2f%n", total);
    }
}
