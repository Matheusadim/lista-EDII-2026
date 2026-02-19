package tarefa2;
import java.util.Scanner;
import java.util.ArrayList;

// 1. Classe que representa a Operação (Requisito da imagem 2)
class Operacao {
    String comando;
    String dado;

    public Operacao(String comando, String dado) {
        this.comando = comando;
        this.dado = dado;
    }
}

// 2. Classe Pilha implementada manualmente (Requisito da imagem 2)
class Pilha {
    private ArrayList<Operacao> lista = new ArrayList<>();

    public void push(Operacao op) {
        lista.add(op);
    }

    public Operacao pop() {
        if (is_empty()) return null;
        return lista.remove(lista.size() - 1);
    }

    public Operacao peek() {
        if (is_empty()) return null;
        return lista.get(lista.size() - 1);
    }

    public boolean is_empty() {
        return lista.isEmpty();
    }
}

// 3. Classe Principal do Editor
public class EditorTextoFinal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder textoAtual = new StringBuilder();
        Pilha pilhaDesfazer = new Pilha();
        Pilha pilhaRefazer = new Pilha();

        System.out.println("Editor Iniciado. Comandos: INSERIR, REMOVER, DESFAZER, REFAZER, IMPRIMIR, SAIR.");

        while (true) {
            System.out.print("> ");
            String entrada = scanner.nextLine();
            if (entrada.trim().isEmpty()) continue;

            String[] partes = entrada.split(" ", 2);
            String comando = partes[0].toUpperCase();

            switch (comando) {
                case "INSERIR":
                    if (partes.length < 2) {
                        System.out.println("Erro: Informe o texto para inserir.");
                    } else { 
                        String textoParaInserir = partes[1];
                        textoAtual.append(textoParaInserir);
                        pilhaDesfazer.push(new Operacao("INSERIR", textoParaInserir));
                        // Limpa a pilha de refazer após nova ação
                        while (!pilhaRefazer.is_empty()) { pilhaRefazer.pop(); }
                     }
                    break;

                case "REMOVER":
                    if (partes.length < 2) {
                        System.out.println("Erro: Informe a quantidade de caracteres.");
                    } else {
                        int n = Integer.parseInt(partes[1]);
                        int inicio = Math.max(0, textoAtual.length() - n);
                        String removido = textoAtual.substring(inicio);
                        textoAtual.delete(inicio, textoAtual.length());
                        
                        pilhaDesfazer.push(new Operacao("REMOVER", removido));
                        while (!pilhaRefazer.is_empty()) { pilhaRefazer.pop(); }
                    }
                    break;

                case "DESFAZER":
                    if (pilhaDesfazer.is_empty()) {
                        System.out.println("Nada para desfazer.");
                    } else {
                        Operacao op = pilhaDesfazer.pop();
                        if (op.comando.equals("INSERIR")) {
                            int len = op.dado.length();
                            textoAtual.delete(textoAtual.length() - len, textoAtual.length());
                        } else {
                            textoAtual.append(op.dado);
                        }
                        pilhaRefazer.push(op);
                    }
                    break;

                case "REFAZER":
                    if (pilhaRefazer.is_empty()) {
                        System.out.println("Nada para refazer.");
                    } else {
                        Operacao op = pilhaRefazer.pop();
                        if (op.comando.equals("INSERIR")) {
                            textoAtual.append(op.dado);
                        } else {
                            int len = op.dado.length();
                            textoAtual.delete(textoAtual.length() - len, textoAtual.length());
                        }
                        pilhaDesfazer.push(op);
                    }
                    break;

                case "IMPRIMIR":
                    System.out.println(">> " + textoAtual.toString());
                    break;

                case "SAIR":
                    System.out.println("Encerrando...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Comando desconhecido.");
                    break;
            }
        }
    }
}