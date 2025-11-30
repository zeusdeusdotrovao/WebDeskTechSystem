import java.util.ArrayList; // Importa a lista dinâmica (array que cresce)
import java.util.List;      // Importa a interface List

public class ListaClientes {
    private List<Cliente> lista;     // Declara a lista de Clientes
    private PilhaOperacoes pilhaLog; // Referência para o log

    // Construtor
    public ListaClientes(PilhaOperacoes pilhaLog) {
        this.lista = new ArrayList<>(); // Cria a lista vazia
        this.pilhaLog = pilhaLog;
    }

    // Adiciona cliente no fim da lista
    public void cadastrarCliente(Cliente cliente) {
        lista.add(cliente); // .add() na lista insere na próxima posição livre
        System.out.println("Cliente cadastrado.");
        pilhaLog.registrarOperacao("Cadastrou cliente ID " + cliente.getId());
    }

    // Remove cliente buscando pelo ID
    public void removerCliente(int id) {
        // removeIf é um método moderno (Java 8+).
        // Lê-se: "Remova se o ID do cliente 'c' for igual ao 'id' passado"
        boolean removido = lista.removeIf(c -> c.getId() == id);
        
        if (removido) {
            System.out.println("Cliente removido.");
            pilhaLog.registrarOperacao("Removeu cliente ID " + id);
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }

    // Busca linear (percorre um por um)
    public void buscarCliente(int id) {
        // Percorre toda a lista
        for (Cliente c : lista) {
            if (c.getId() == id) { // Se achar o ID igual
                System.out.println("Cliente encontrado: " + c);
                return; // Encerra o método pois já achou
            }
        }
        // Se o loop acabar e não tiver retornado, é porque não achou
        System.out.println("Cliente ID " + id + " não encontrado.");
    }

    // Lista todos os itens
    public void listarClientes() {
        if (lista.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        System.out.println("--- Lista de Clientes ---");
        for (Cliente c : lista) {
            System.out.println(c);
        }
    }
}