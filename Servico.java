public class Servico { // Define a classe Servico (para a Árvore)
    private int codigo;       // Código numérico (será a chave de busca na árvore)
    private String nome;      // Nome do serviço
    private String descricao; // Detalhes do serviço

    // Construtor
    public Servico(int codigo, String nome, String descricao) {
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
    }

    // Getter necessário para a árvore comparar se um código é maior ou menor
    public int getCodigo() { return codigo; }

    // Formatação para impressão
    @Override
    public String toString() {
        return "[" + codigo + "] " + nome + " - " + descricao;
    }
}