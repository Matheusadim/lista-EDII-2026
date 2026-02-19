package tarefa1;
import java.util.LinkedList;

public class FilaImpressao {
    private LinkedList<TrabalhoImpressao> fila;

    public FilaImpressao() {
        this.fila = new LinkedList<>();
    }

    // Operação: Adicionar trabalho (enqueue)
    public void enqueue(TrabalhoImpressao trabalho) {
        fila.addLast(trabalho);
        System.out.println("Sucesso: Trabalho adicionado à fila.");
    }

    // Operação: Imprimir próximo trabalho (dequeue)
    public TrabalhoImpressao dequeue() {
        if (estaVazia()) {
            return null;
        }
        return fila.removeFirst();
    }

    // Operação: Verificar fila vazia
    public boolean estaVazia() {
        return fila.isEmpty();
    }

    // Operação: Exibir fila
    public void exibirFila() {
        if (estaVazia()) {
            System.out.println("A fila de impressão está vazia no momento.");
            return;
        }else{
        System.out.println("\n--- Fila de Impressão Atual ---");
        for (int i = 0; i < fila.size(); i++) {
            System.out.println((i + 1) + "º: " + fila.get(i));
        }
    }
        System.out.println("-------------------------------\n");
    }
}