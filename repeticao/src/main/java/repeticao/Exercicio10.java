package repeticao;

/** Repetir um menu até o usuário escolher sair. */
public class Exercicio10 {
    public static void main(String[] args) {
        Entrada entrada = new Entrada();
        int opcao;
        do {
            opcao = entrada.inteiro("1 - Ver mensagem | 0 - Sair");
            switch (opcao) {
                case 1 -> System.out.println("Bem-vindo ao exercício de menu.");
                case 0 -> System.out.println("Encerrado.");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}
