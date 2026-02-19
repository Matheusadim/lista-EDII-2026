class Playlist {
    private Musica cabeca; // Início da nossa playlist

    public Playlist() {
        this.cabeca = null;
    }

    // 1. Adicionar ao final
    public void adicionar_musica(String titulo, String artista) {
        Musica novaMusica = new Musica(titulo, artista);
        if (cabeca == null) {
            cabeca = novaMusica;
        } else {
            Musica atual = cabeca;
            while (atual.proximo != null) { // Percorre até o último
                atual = atual.proximo;
            }
            atual.proximo = novaMusica;
        }
        System.out.println("Música adicionada com sucesso!");
    }

    // 2. Remover música por título
    public void remover_musica(String titulo) {
        if (cabeca == null) {
            System.out.println("Playlist vazia!");
            return;
        }

        // Caso a música seja a primeira da lista
        if (cabeca.titulo.equalsIgnoreCase(titulo)) {
            cabeca = cabeca.proximo;
            System.out.println("Música removida!");
            return;
        }

        Musica atual = cabeca;
        while (atual.proximo != null && !atual.proximo.titulo.equalsIgnoreCase(titulo)) {
            atual = atual.proximo;
        }

        if (atual.proximo != null) {
            atual.proximo = atual.proximo.proximo; // "Pula" o nó removido
            System.out.println("Música removida!");
        } else {
            System.out.println("Música não encontrada.");
        }
    }

    // 3. Buscar música
    public void buscar_musica(String titulo) {
        Musica atual = cabeca;
        while (atual != null) {
            if (atual.titulo.equalsIgnoreCase(titulo)) {
                System.out.println("Encontrada: " + atual);
                return;
            }
            atual = atual.proximo;
        }
        System.out.println("Música não encontrada.");
    }

    // 4. Listar todas
    public void listar_musicas() {
        if (cabeca == null) {
            System.out.println("Sua playlist está vazia.");
            return;
        }
        Musica atual = cabeca;
        System.out.println("\n--- Sua Playlist ---");
        while (atual != null) {
            System.out.println("- " + atual);
            atual = atual.proximo;
        }
    }
}