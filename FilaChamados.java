import java.util.LinkedList; // Importa LinkedList (usada como base para fila)
import java.util.Queue;      // Importa a interface Queue (Fila)

public class FilaChamados {
    private Queue<Chamado> fila;     // Declara a fila que armazenará objetos 'Chamado'
    private PilhaOperacoes pilhaLog; // Declara uma referência para a pilha de logs

    // Construtor recebe a pilhaLog para poder registrar as ações
    public FilaChamados(PilhaOperacoes pilhaLog) {
        this.fila = new LinkedList<>(); // Instancia a fila usando LinkedList
        this.pilhaLog = pilhaLog;       // Guarda a referência da pilha recebida
    }

    // Método para entrar na fila (Enfileirar)
    public void inserirChamado(Chamado chamado) {
        fila.add(chamado); // .add() insere o elemento no FINAL da fila
        System.out.println("Chamado inserido com sucesso!");
        // Usa a pilha para registrar que essa ação aconteceu
        pilhaLog.registrarOperacao("Inseriu chamado: " + chamado); 
    }

    // Método para atender (Desenfileirar)
    public void atenderProximo() {
        if (fila.isEmpty()) { // Verifica se tem alguém na fila
            System.out.println("Não há chamados na fila.");
        } else {
            // .poll() remove e retorna o elemento do INÍCIO da fila (o mais antigo)
            Chamado atendido = fila.poll(); 
            System.out.println("Atendendo: " + atendido);
            // Registra a ação na pilha
            pilhaLog.registrarOperacao("Atendeu chamado: " + atendido);
        }
    }

    // Método para apenas ver quem está na fila
    public void listarFila() {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia.");
            return;
        }
        System.out.println("--- Fila de Chamados ---");
        // "For-each": Para cada objeto 'c' do tipo Chamado dentro da 'fila'
        for (Chamado c : fila) {
            System.out.println(c); // Imprime o chamado
        }
    }
}