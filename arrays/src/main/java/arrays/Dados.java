package arrays;

import java.util.Arrays;

final class Dados {
    private final Entrada entrada = new Entrada();

    int inteiro(String rotulo) {
        return entrada.inteiro(rotulo);
    }

    String texto(String rotulo) {
        return entrada.texto(rotulo);
    }

    int[] inteiros(String rotulo, int tamanho) {
        int[] valores = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            valores[i] = inteiro(rotulo + " " + (i + 1));
        }
        return valores;
    }

    double[] decimais(String rotulo, int tamanho) {
        double[] valores = new double[tamanho];
        for (int i = 0; i < tamanho; i++) {
            valores[i] = entrada.decimal(rotulo + " " + (i + 1));
        }
        return valores;
    }

    String[] textos(String rotulo, int tamanho) {
        String[] valores = new String[tamanho];
        for (int i = 0; i < tamanho; i++) {
            valores[i] = texto(rotulo + " " + (i + 1));
        }
        return valores;
    }

    int[][] matriz(int linhas, int colunas) {
        int[][] valores = new int[linhas][];
        for (int linha = 0; linha < linhas; linha++) {
            valores[linha] = inteiros("Linha " + (linha + 1) + ", coluna", colunas);
        }
        return valores;
    }

    static void mostrar(int[] valores) {
        System.out.println(Arrays.toString(valores));
    }

    static void mostrar(int[][] valores) {
        for (int[] linha : valores) {
            mostrar(linha);
        }
    }

    static int indice(String[] nomes, String procurado) {
        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].equalsIgnoreCase(procurado)) {
                return i;
            }
        }
        return -1;
    }

    static double media(double[] valores) {
        double soma = 0;
        for (double valor : valores) {
            soma += valor;
        }
        return soma / valores.length;
    }
}
