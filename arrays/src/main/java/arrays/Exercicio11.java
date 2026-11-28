package arrays;

/** Buscar um nome sem diferenciar letras maiúsculas de minúsculas. */
public class Exercicio11 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        String[] nomes = dados.textos("Nome", 5);
        int indice = Dados.indice(nomes, dados.texto("Nome procurado"));
        System.out.println(indice >= 0 ? "Encontrado: " + nomes[indice] : "Nome não encontrado.");
    }
}
