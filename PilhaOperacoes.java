import java.util.Stack; // Importa a classe Stack pronta do Java

public class PilhaOperacoes {
    private Stack<String> historico; // Declara a variável da pilha que guardará textos (Strings)

    // Construtor
    public PilhaOperacoes() {
        this.historico = new Stack<>(); // Inicializa a pilha vazia na memória
    }

    // Método para adicionar uma ação no topo da pilha
    public void registrarOperacao(String operacao) {
        historico.push(operacao); // O método .push() empilha o elemento no topo
        System.out.println("[LOG] Operação registrada: " + operacao); // Feedback visual
    }

    // Método para remover a última ação feita (Simula Ctrl+Z)
    public void desfazerUltimaOperacao() {
        if (historico.isEmpty()) { // Verifica se a pilha está vazia
            System.out.println("Nenhuma operação para desfazer.");
        } else {
            String op = historico.pop(); // O método .pop() remove e retorna o elemento do TOPO
            System.out.println("Desfazendo operação (apenas registro): " + op);
        }
    }

    // Método para mostrar o histórico sem apagar nada
    public void listarOperacoes() {
        if (historico.isEmpty()) { // Se vazia, avisa e sai
            System.out.println("Pilha de operações vazia.");
            return; // Encerra o método aqui
        }
        System.out.println("--- Histórico de Operações (Topo -> Base) ---");
        
        // Laço FOR percorrendo do final (size-1) até o início (0)
        // Isso é feito para imprimir visualmente como uma pilha (o mais recente primeiro)
        for (int i = historico.size() - 1; i >= 0; i--) {
            System.out.println(historico.get(i)); // Imprime o item na posição i
        }
    }
}