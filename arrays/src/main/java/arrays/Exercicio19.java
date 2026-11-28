package arrays;

/** Trocar o primeiro e o último elemento de um vetor. */
public class Exercicio19 {
    public static void main(String[] args) {
        int[] valores = new Dados().inteiros("Número", 5);
        int ultimo = valores.length - 1;
        int primeiroValor = valores[0];
        valores[0] = valores[ultimo];
        valores[ultimo] = primeiroValor;
        Dados.mostrar(valores);
    }
}
