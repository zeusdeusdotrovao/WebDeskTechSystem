import java.util.Scanner; // Importa o leitor de teclado

public class HelpDeskTechSystem {
    // Scanner estático para ser usado em todos os métodos
    private static Scanner scanner = new Scanner(System.in);
    
    // Instanciação (criação) dos gerenciadores.
    // 'static' permite que sejam acessados dentro do 'main' sem criar um objeto HelpDeskTechSystem
    private static PilhaOperacoes pilhaManager = new PilhaOperacoes();
    // Note que passamos 'pilhaManager' para os outros, para todos compartilharem o mesmo log
    private static FilaChamados filaManager = new FilaChamados(pilhaManager);
    private static ListaClientes listaManager = new ListaClientes(pilhaManager);
    private static ArvoreServicos arvoreManager = new ArvoreServicos(pilhaManager);

    public static void main(String[] args) { // Ponto de partida do programa
        int opcao = -1; // Variável de controle do menu
        
        // Loop principal: repete enquanto opção não for 0
        while (opcao != 0) {
            // Impressão do Menu
            System.out.println("\n==== MENU PRINCIPAL - HELPDESKTECH ====");
            System.out.println("1 - Gerenciar Fila de Chamados");
            System.out.println("2 - Gerenciar Pilha de Operações");
            System.out.println("3 - Gerenciar Lista de Clientes");
            System.out.println("4 - Gerenciar Árvore de Serviços");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            
            // Tratamento de erro (Try-Catch) caso o usuário digite letra em vez de número
            try {
                opcao = Integer.parseInt(scanner.nextLine()); // Lê o número
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue; // Volta para o início do while
            }

            // Direciona para o sub-menu correto
            switch (opcao) {
                case 1: menuFila(); break;   // Chama método do menu de fila
                case 2: menuPilha(); break;  // Chama método do menu de pilha
                case 3: menuLista(); break;  // Chama método do menu de lista
                case 4: menuArvore(); break; // Chama método do menu de árvore
                case 0: System.out.println("Encerrando sistema..."); break;
                default: System.out.println("Opção inválida!");
            }
        }
        scanner.close(); // Fecha o leitor para liberar memória
    }

    // --- SUB-MENUS (Métodos auxiliares para organizar o código) ---

    private static void menuFila() {
        int op = -1;
        while (op != 0) {
            System.out.println("\n--- FILA DE CHAMADOS ---");
            System.out.println("1 - Inserir Chamado");
            System.out.println("2 - Atender Próximo");
            System.out.println("3 - Listar Fila");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");
            op = Integer.parseInt(scanner.nextLine()); // Leitura da opção

            switch (op) {
                case 1: // Leitura dos dados e inserção
                    System.out.print("Código do chamado: ");
                    int cod = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nome do cliente: ");
                    String nome = scanner.nextLine();
                    System.out.print("Descrição: ");
                    String desc = scanner.nextLine();
                    // Cria o objeto Chamado e manda para a fila
                    filaManager.inserirChamado(new Chamado(cod, nome, desc));
                    break;
                case 2: // Atendimento
                    filaManager.atenderProximo();
                    break;
                case 3: // Listagem
                    filaManager.listarFila();
                    break;
                case 0: break; // Apenas sai do loop
                default: System.out.println("Opção inválida.");
            }
        }
    }

    // (A lógica dos outros menus segue o mesmo padrão acima)
    private static void menuPilha() {
        int op = -1;
        while (op != 0) {
            System.out.println("\n--- PILHA DE OPERAÇÕES ---");
            System.out.println("1 - Listar Histórico");
            System.out.println("2 - Desfazer Última Operação (Simulação)");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");
            op = Integer.parseInt(scanner.nextLine());

            switch (op) {
                case 1: pilhaManager.listarOperacoes(); break;
                case 2: pilhaManager.desfazerUltimaOperacao(); break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    private static void menuLista() {
        int op = -1;
        while (op != 0) {
            System.out.println("\n--- LISTA DE CLIENTES ---");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Remover Cliente");
            System.out.println("3 - Buscar Cliente");
            System.out.println("4 - Listar Clientes");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");
            op = Integer.parseInt(scanner.nextLine());

            switch (op) {
                case 1:
                    System.out.print("ID do Cliente: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    listaManager.cadastrarCliente(new Cliente(id, nome, email));
                    break;
                case 2:
                    System.out.print("ID para remover: ");
                    int idRem = Integer.parseInt(scanner.nextLine());
                    listaManager.removerCliente(idRem);
                    break;
                case 3:
                    System.out.print("ID para buscar: ");
                    int idBusca = Integer.parseInt(scanner.nextLine());
                    listaManager.buscarCliente(idBusca);
                    break;
                case 4: listaManager.listarClientes(); break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    private static void menuArvore() {
        int op = -1;
        while (op != 0) {
            System.out.println("\n--- ÁRVORE DE SERVIÇOS ---");
            System.out.println("1 - Inserir Serviço");
            System.out.println("2 - Buscar Serviço");
            System.out.println("3 - Listar Serviços (Ordem Crescente)");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");
            op = Integer.parseInt(scanner.nextLine());

            switch (op) {
                case 1:
                    System.out.print("Código do Serviço: ");
                    int cod = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nome do Serviço: ");
                    String nome = scanner.nextLine();
                    System.out.print("Descrição: ");
                    String desc = scanner.nextLine();
                    arvoreManager.inserir(new Servico(cod, nome, desc));
                    break;
                case 2:
                    System.out.print("Código para buscar: ");
                    int codBusca = Integer.parseInt(scanner.nextLine());
                    arvoreManager.buscar(codBusca);
                    break;
                case 3: arvoreManager.listarEmOrdem(); break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        }
    }
}