package tarefa2;
// Representa uma ação no editor
class Operacao {
    String comando; // INSERIR ou REMOVER
    String dado;    // O texto inserido ou o texto que foi apagado

    public Operacao(String comando, String dado) {   
        this.comando = comando;
        this.dado = dado;
    }
}

// Implementação manual da Pilha pedida no requisito
class Pilha {
    private java.util.ArrayList<Operacao> elementos = new java.util.ArrayList<>();

    public void push(Operacao op) { elementos.add(op);}  
    
    public Operacao pop() {
        if (is_empty()) return null;
        return elementos.remove(elementos.size() - 1);
    }

    public Operacao peek() {
        if (is_empty()) return null;
        return elementos.get(elementos.size() - 1);
    }

    public boolean is_empty() { return elementos.isEmpty(); }
}