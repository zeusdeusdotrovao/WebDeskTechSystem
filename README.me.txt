 Projeto HelpDeskTech - Protótipo de Estruturas de Dados

 Autores
- Klecius Thiago 01784347
- Ruan Nicolas 01784105
- Marlos Brehno 01784054
- Victor Silva Santos 01818040

 Como Compilar e Executar
1. Certifique-se de ter o JDK instalado.
2. Compile todos os arquivos .java:
   javac *.java
3. Execute a classe principal:
   java HelpDeskTechSystem

 Descrição das Estruturas

 1. Fila (Queue) - Gestão de Chamados
Utilizada a estrutura FIFO (First-In, First-Out).
- Implementação: Java Queue/LinkedList.
- Justificativa: Garante que os chamados sejam atendidos na ordem exata de chegada.

 2. Pilha (Stack) - Histórico de Operações
Utilizada a estrutura LIFO (Last-In, First-Out).
- Implementação: Java Stack.
- Funcionalidade: Registra automaticamente ações realizadas nos outros módulos (Inserção de cliente, atendimento de chamado, etc). Permite visualizar a última ação feita e simular um "Ctrl+Z".

 3. Lista (List) - Gestão de Clientes
Utilizada lista dinâmica.
- Implementação: Java ArrayList.
- Justificativa: Permite acesso aleatório e busca flexível, ideal para cadastros onde a ordem de inserção não é o fator crítico, mas sim a capacidade de buscar e remover por ID.

 4. Árvore Binária de Busca (BST) - Catálogo de Serviços
Utilizada estrutura de árvore implementada manualmente (Classe No).
- Implementação: Nó com referências esquerda/direita e recursão.
- Justificativa: Permite buscas rápidas (complexidade média O(log n)) pelo código do serviço e listagem ordenada automaticamente através do percurso In-Order.