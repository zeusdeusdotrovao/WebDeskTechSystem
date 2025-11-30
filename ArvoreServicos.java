public class ArvoreServicos {
    
    // Classe interna privada: define o que é um "Nó" da árvore
    private class No {
        Servico servico; // O dado guardado no nó
        No esquerda;     // Referência para o filho da esquerda (menores)
        No direita;      // Referência para o filho da direita (maiores)

        // Construtor do Nó
        public No(Servico servico) {
            this.servico = servico;
            this.esquerda = null; // Começa sem filhos
            this.direita = null;
        }
    }

    private No raiz; // O nó principal (topo) da árvore
    private PilhaOperacoes pilhaLog;

    // Construtor da Árvore
    public ArvoreServicos(PilhaOperacoes pilhaLog) {
        this.raiz = null; // Árvore começa vazia
        this.pilhaLog = pilhaLog;
    }

    // Método público para inserir (chama o recursivo)
    public void inserir(Servico servico) {
        raiz = inserirRecursivo(raiz, servico); // Atualiza a raiz com o resultado da inserção
        System.out.println("Serviço inserido na árvore.");
        pilhaLog.registrarOperacao("Inseriu serviço cód " + servico.getCodigo());
    }

    // Método recursivo (que chama a si mesmo) para achar o lugar certo
    private No inserirRecursivo(No atual, Servico servico) {
        // Caso base: se chegou num lugar vazio (null), cria o novo nó aqui
        if (atual == null) {
            return new No(servico);
        }
        
        // Lógica da Árvore Binária de Busca:
        // Se o código novo for MENOR, vai para a ESQUERDA
        if (servico.getCodigo() < atual.servico.getCodigo()) {
            atual.esquerda = inserirRecursivo(atual.esquerda, servico);
        } 
        // Se o código novo for MAIOR, vai para a DIREITA
        else if (servico.getCodigo() > atual.servico.getCodigo()) {
            atual.direita = inserirRecursivo(atual.direita, servico);
        } 
        else {
            // Se for IGUAL, não insere duplicado
            System.out.println("Código de serviço já existe!");
        }
        return atual; // Retorna o nó atual para manter a ligação
    }

    // Método público de busca
    public void buscar(int codigo) {
        No resultado = buscarRecursivo(raiz, codigo); // Inicia a busca pela raiz
        if (resultado != null) {
            System.out.println("Serviço Encontrado: " + resultado.servico);
        } else {
            System.out.println("Serviço com código " + codigo + " não encontrado.");
        }
    }

    // Busca recursiva otimizada (O(log n))
    private No buscarRecursivo(No atual, int codigo) {
        // Caso base: Se nó for nulo (não achou) OU se achou o código igual
        if (atual == null || atual.servico.getCodigo() == codigo) {
            return atual;
        }
        // Se o código procurado é menor, procura só na esquerda
        if (codigo < atual.servico.getCodigo()) {
            return buscarRecursivo(atual.esquerda, codigo);
        }
        // Caso contrário, procura na direita
        return buscarRecursivo(atual.direita, codigo);
    }

    // Método público para listar em ordem (In-Order)
    public void listarEmOrdem() {
        System.out.println("--- Serviços (Ordem Crescente de Código) ---");
        listarInOrderRecursivo(raiz);
    }

    // Percurso Em-Ordem: Esquerda -> Visita -> Direita
    private void listarInOrderRecursivo(No no) {
        if (no != null) { // Se o nó existe
            listarInOrderRecursivo(no.esquerda); // 1. Vai tudo para a esquerda (menores)
            System.out.println(no.servico);      // 2. Imprime o nó atual
            listarInOrderRecursivo(no.direita);  // 3. Vai tudo para a direita (maiores)
        }
    }
}