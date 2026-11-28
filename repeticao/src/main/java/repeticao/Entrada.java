package repeticao;

import java.util.Scanner;

final class Entrada {
    private final Scanner console = new Scanner(System.in);

    String texto(String mensagem) {
        System.out.print(mensagem + ": ");
        return console.nextLine().strip();
    }

    int inteiro(String mensagem) {
        return Integer.parseInt(texto(mensagem));
    }

    double decimal(String mensagem) {
        double numero = Double.parseDouble(texto(mensagem).replace(',', '.'));
        if (!Double.isFinite(numero)) {
            throw new IllegalArgumentException("Informe um número finito.");
        }
        return numero;
    }
}
