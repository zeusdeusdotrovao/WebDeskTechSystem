public class Chamado { // Define a classe pública Chamado
    // Atributos privados (encapsulamento) para armazenar os dados do chamado
    private int codigo;         // Armazena o número identificador do chamado
    private String nomeCliente; // Armazena o nome do cliente que abriu o chamado
    private String descricao;   // Armazena o texto descrevendo o problema

    // Construtor: Método chamado ao criar um novo objeto 'new Chamado(...)'
    public Chamado(int codigo, String nomeCliente, String descricao) {
        this.codigo = codigo;           // Atribui o valor recebido ao atributo da classe
        this.nomeCliente = nomeCliente; // Atribui o nome recebido ao atributo da classe
        this.descricao = descricao;     // Atribui a descrição recebida ao atributo da classe
    }

    // Sobrescrita do método toString para imprimir o objeto de forma legível
    @Override 
    public String toString() {
        // Retorna uma String formatada com os dados do chamado
        return "Chamado #" + codigo + " | Cliente: " + nomeCliente + " | Descrição: " + descricao;
    }
}