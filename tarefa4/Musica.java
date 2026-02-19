class Musica {
    String titulo;
    String artista;
    Musica proximo; // O "ponteiro" para a próxima música da lista

    public Musica(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
        this.proximo = null; // Inicialmente, não aponta para ninguém
    }

    @Override
    public String toString() {
        return "Título: " + titulo + " | Artista: " + artista;
    }
}