package tarefa1;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FilaImpressao impressora = new FilaImpressao();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        System.out.println("Bem-vindo ao Sistema de Impressão da Universidade!");

        while (opcao != 0) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Adicionar trabalho à fila");
            System.out.println("2 - Imprimir próximo trabalho");
            System.out.println("3 - Exibir fila completa");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            
            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.print("ID do Aluno: ")   ;
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nome do Arquivo: ");
                        String nome = scanner.nextLine();
                        System.out.print("Número de Páginas: ");
                        int paginas = Integer.parseInt(scanner.nextLine());
                        
                        impressora.enqueue(new TrabalhoImpressao(id, nome, paginas));
                        break;

                    case 2:
                        TrabalhoImpressao trabalhoProcessado = impressora.dequeue();
                        if (trabalhoProcessado != null) {
                            System.out.println("IMPRIMINDO: " + trabalhoProcessado);
                        } else {
                            System.out.println("Erro: Não há trabalhos para imprimir.");
                        }
                        break;

                    case 3:
                        impressora.exibirFila();
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, insira um valor válido.");
            }
        }
        scanner.close();
    }
}