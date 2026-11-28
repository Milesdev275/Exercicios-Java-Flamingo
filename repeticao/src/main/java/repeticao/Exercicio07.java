package repeticao;

/** Contar vendas e somar os valores. */
public class Exercicio07 {
    public static void main(String[] args) {
        Entrada entrada = new Entrada();
        int quantidade = entrada.inteiro("Quantidade de vendas");
        double total = 0;
        for (int venda = 1; venda <= quantidade; venda++) {
            total += entrada.decimal("Valor da venda " + venda);
        }
        System.out.printf("%d venda(s), total R$ %.2f%n", quantidade, total);
    }
}
