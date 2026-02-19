package tarefa1;
public class TrabalhoImpressao {
    private int idAluno;
    private String nomeArquivo;
    private int numPaginas;

    public TrabalhoImpressao(int idAluno, String nomeArquivo, int numPaginas) {
        this.idAluno = idAluno;
        this.nomeArquivo = nomeArquivo;
        this.numPaginas = numPaginas;
    }

    @Override
    public String toString() {
        return "[ID Aluno: " + idAluno + " | Arquivo: '" + nomeArquivo + "' | Páginas: " + numPaginas + "]";
    }
}