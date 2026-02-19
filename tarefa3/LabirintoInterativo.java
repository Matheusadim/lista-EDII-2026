package tarefa3;
import java.util.Scanner;

public class LabirintoInterativo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. O usuário define o tamanho do mapa
        System.out.println("Digite o número de linhas e colunas (Ex: 5 5):");
        int linhas = scanner.nextInt();
        int colunas = scanner.nextInt();
        scanner.nextLine(); // Limpa o buffer

        char[][] mapa = new char[linhas][colunas];
        int startX = -1, startY = -1;
        int exitX = -1, exitY = -1;

        // 2. O usuário digita o labirinto linha por linha
        System.out.println("Digite o labirinto (#=Parede, .=Caminho, E=Entrada, S=Saida):");
        for (int i = 0; i < linhas; i++) {
            String linhaTxt = scanner.nextLine();
            for (int j = 0; j < colunas; j++) {
                mapa[i][j] = linhaTxt.charAt(j);
                // Já identifica onde está a entrada e a saída enquanto lê
                if (mapa[i][j] == 'E') { startX = i; startY = j; }
                if (mapa[i][j] == 'S') { exitX = i; exitY = j; }
            }
        }

        // 3. Resolve usando recursividade
        boolean[][] visitado = new boolean[linhas][colunas];
        System.out.println("\nResolvendo...");
        
        if (buscarCaminho(mapa, startX, startY, exitX, exitY, visitado)) {
            imprimirMapa(mapa);
        } else {
            System.out.println("Labirinto sem saída.");
        }
    }

    // Função recursiva pedida no exercício
    public static boolean buscarCaminho(char[][] matriz, int x, int y, int outX, int outY, boolean[][] visitado) {
        // Caso Base: Fora dos limites ou parede ou já visitado
        if (x < 0 || x >= matriz.length || y < 0 || y >= matriz[0].length) return false;
        if (matriz[x][y] == '#' || visitado[x][y]) return false;

        // Caso Base: Chegou na saída
        if (x == outX && y == outY) return true;

        // Marca como visitado e coloca o rastro '*'
        visitado[x][y] = true;
        boolean ehEntrada = (matriz[x][y] == 'E');
        if (!ehEntrada) matriz[x][y] = '*';

        // Tenta as 4 direções: Baixo, Cima, Direita, Esquerda
        if (buscarCaminho(matriz, x + 1, y, outX, outY, visitado)) return true;
        if (buscarCaminho(matriz, x - 1, y, outX, outY, visitado)) return true;
        if (buscarCaminho(matriz, x, y + 1, outX, outY, visitado)) return true;
        if (buscarCaminho(matriz, x, y - 1, outX, outY, visitado)) return true;

        // Backtracking: se não achou saída por aqui, limpa o '*'
        if (!ehEntrada) matriz[x][y] = '.';
        return false;
    }

    public static void imprimirMapa(char[][] matriz) {
        for (char[] linha : matriz) {
            for (char c : linha) System.out.print(c + " ");
            System.out.println();
        }
    }
}