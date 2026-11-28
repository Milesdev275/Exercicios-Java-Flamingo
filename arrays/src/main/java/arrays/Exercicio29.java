package arrays;

/** Usar um menu para listar e buscar nomes. */
public class Exercicio29 {
    public static void main(String[] args) {
        Dados dados = new Dados();
        String[] nomes = dados.textos("Nome", 4);
        int opcao;
        do {
            opcao = dados.inteiro("1 - Buscar | 2 - Listar | 0 - Sair");
            switch (opcao) {
                case 1 -> {
                    int indice = Dados.indice(nomes, dados.texto("Nome procurado"));
                    System.out.println(indice >= 0 ? nomes[indice] : "Nome não encontrado.");
                }
                case 2 -> System.out.println(java.util.Arrays.toString(nomes));
                case 0 -> System.out.println("Encerrado.");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}
