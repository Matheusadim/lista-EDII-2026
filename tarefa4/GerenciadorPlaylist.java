import java.util.Scanner;

public class GerenciadorPlaylist {
    public static void main(String[] args) {
        Playlist minhaLista = new Playlist();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n1-Add | 2-Remover | 3-Buscar | 4-Listar | 0-Sair");
            System.out.print("Escolha: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    System.out.print("Título: "); String t = scanner.nextLine();
                    System.out.print("Artista: "); String a = scanner.nextLine();
                    minhaLista.adicionar_musica(t, a);
                    break;
                case 2:
                    System.out.print("Título para remover: ");
                    minhaLista.remover_musica(scanner.nextLine()); 
                    break;
                case 3: 
                    System.out.print("Título para buscar: ");
                    minhaLista.buscar_musica(scanner.nextLine());
                    break;
                case 4:
                    minhaLista.listar_musicas();
                    break;
            }
        }
        scanner.close();
    }
}