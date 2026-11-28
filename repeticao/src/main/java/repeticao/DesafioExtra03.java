package repeticao;

/** Exibir os primeiros termos da sequência de Fibonacci. */
public class DesafioExtra03 {
    public static void main(String[] args) {
        int quantidade = new Entrada().inteiro("Quantidade de termos (1 a 92)");
        if (quantidade < 1 || quantidade > 92) {
            System.out.println("Quantidade fora do intervalo.");
            return;
        }
        long atual = 0;
        long proximo = 1;
        for (int termo = 0; termo < quantidade; termo++) {
            System.out.println(atual);
            long soma = atual + proximo;
            atual = proximo;
            proximo = soma;
        }
    }
}
