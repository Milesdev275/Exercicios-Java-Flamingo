package arrays;

/** Calcular o total de vendas de cada vendedor ao longo de três dias. */
public class Exercicio49 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        String[] vendedores = dados.textos("Vendedor", 3);
        double[][] vendas = new double[vendedores.length][];
        for (int vendedor = 0; vendedor < vendedores.length; vendedor++) {
            vendas[vendedor] = dados.decimais(vendedores[vendedor] + ", venda do dia", 3);
        }
        for (int vendedor = 0; vendedor < vendedores.length; vendedor++) {
            double total = 0;
            for (double valor : vendas[vendedor]) {
                total += valor;
            }
            System.out.printf("%s: R$ %.2f%n", vendedores[vendedor], total);
        }
    }
}
