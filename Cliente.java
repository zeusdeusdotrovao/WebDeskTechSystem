public class Cliente { // Define a classe pública Cliente
    private int id;       // Identificador único do cliente
    private String nome;  // Nome do cliente
    private String email; // E-mail de contato

    // Construtor para inicializar o cliente com dados
    public Cliente(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // Método Getter: Permite que outras classes vejam o ID (usado na busca)
    public int getId() { return id; }
    
    // Método Getter: Permite ver o nome
    public String getNome() { return nome; }

    // Formatação de como o Cliente aparece no console
    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Email: " + email;
    }
}