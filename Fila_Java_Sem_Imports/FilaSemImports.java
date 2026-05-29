
// 1. CRIANDO A ESTRUTURA DO NÓ
class Node {
    String nome;
    Node proximo; // Aponta para o próximo Nó na fila

    public Node(String nome) {
        this.nome = nome;
        this.proximo = null; // Quando criado, ele não aponta para ninguém ainda
    }
}

// 2. CRIANDO A NOSSA PRÓPRIA MINHA-FILA DO ZERO
class MinhaFila {
    private Node inicio; // Aponta para o primeiro da fila (Front)
    private Node fim;    // Aponta para o último da fila (Rear)

    public MinhaFila() {
        this.inicio = null;
        this.fim = null;
    }

    // A. INSERÇÃO (Enqueue)
    public void cadastrar(String nome) {
        Node novoNo = new Node(nome);

        // Se a fila estiver vazia, o novo nó é o início e o fim ao mesmo tempo
        if (this.inicio == null) {
            this.inicio = novoNo;
            this.fim = novoNo;
        } else {
            // O atual fim aponta para o novo nó, e o novo nó passa a ser o fim
            this.fim.proximo = novoNo;
            this.fim = novoNo;
        }
        System.out.println("Cliente [" + nome + "] entrou na fila.");
    }

    // B. PERCORRIMENTO (Traversal)
    public void mostrar() {
        System.out.println("------------------------------");
        if (this.inicio == null) {
            System.out.println("Fila atual: Vazia.");
            return;
        }

        System.out.println("Percorrendo a fila atual:");
        Node atual = this.inicio; // Começa do início
        int posicao = 1;

        // Enquanto o nó atual não for nulo, vai andando para o próximo
        while (atual != null) {
            System.out.println(posicao + "º da fila: " + atual.nome);
            atual = atual.proximo; 
            posicao++;
        }
    }

    // C. EXCLUSÃO INDIVIDUAL (Dequeue)
    public void atender() {
        System.out.println("------------------------------");
        if (this.inicio == null) {
            System.out.println("A fila ja esta vazia! Nenhum cliente para atender.");
            return;
        }

        // Salva o nome do cliente que está saindo
        String clienteAtendido = this.inicio.nome;
        
        // O início da fila passa a ser o segundo nó (isolando o primeiro)
        this.inicio = this.inicio.proximo;

        // Se a fila ficou vazia após a remoção, o fim também vira null
        if (this.inicio == null) {
            this.fim = null;
        }

        System.out.println("O cliente [" + clienteAtendido + "] foi atendido e removido da fila.");
    }

    // D. LEITURA (Peek)
    public void visualizarProximo() {
        System.out.println("------------------------------");
        if (this.inicio == null) {
            System.out.println("A fila esta vazia. Nao ha proximo cliente.");
        } else {
            System.out.println("O proximo cliente sera [" + this.inicio.nome + "].");
        }
    }

    // E. EXCLUSÃO EM MASSA (Clear)
    public void limpar() {
        System.out.println("------------------------------");
        this.inicio = null;
        this.fim = null;
        System.out.println("Fila limpa com sucesso.");
    }

    // F. EDIÇÃO (Update)
    public void editar(String nomeAntigo, String nomeNovo) {
        System.out.println("------------------------------");
        if (this.inicio == null) {
            System.out.println("A fila esta vazia. Nao ha ninguem para editar.");
            return;
        }

        Node atual = this.inicio;
        boolean encontrado = false;

        // Percorre a fila procurando pelo nome antigo
        while (atual != null) {
            if (atual.nome.equalsIgnoreCase(nomeAntigo)) {
                atual.nome = nomeNovo; // Altera o dado diretamente no Nó
                encontrado = true;
                break; 
            }
            atual = atual.proximo;
        }

        if (encontrado) {
            System.out.println("Cliente editado com sucesso de [" + nomeAntigo + "] para [" + nomeNovo + "].");
        } else {
            System.out.println("Cliente [" + nomeAntigo + "] nao encontrado na fila.");
        }
    }
}

// 3. CLASSE PRINCIPAL COM O MENU 
public class FilaSemImports {
    public static void main(String[] args) {
        MinhaFila filaBanco = new MinhaFila();
        Leitura leitura = new Leitura();

        int opc = 99;
        while (opc != 0) {
            System.out.println("------------------------------");
            System.out.println("1 - Cadastrar cliente (Insercao)");
            System.out.println("2 - Mostrar Fila (Percorrimento)");
            System.out.println("3 - Atender proximo (Exclusao)");
            System.out.println("4 - Visualizar proximo (Leitura)");
            System.out.println("5 - Limpar fila (Exclusao em massa)");
            System.out.println("6 - Editar cliente (Edicao)");
            System.out.println("0 - SAIR");
            
            try {
                opc = Integer.parseInt(leitura.entDados("\nSelecione: "));
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite apenas numeros inteiros.");
                opc = 99; 
                continue;
            }

            switch (opc) {
                case 1:
                    String cliente = leitura.entDados("Digite o nome do cliente: ");
                    filaBanco.cadastrar(cliente);
                    break;
                case 2:
                    filaBanco.mostrar();
                    break;
                case 3:
                    filaBanco.atender();
                    break;
                case 4:
                    filaBanco.visualizarProximo();
                    break;
                case 5:
                    filaBanco.limpar();
                    break;
                case 6:
                    String antigo = leitura.entDados("Digite o nome do cliente que deseja editar: ");
                    String novo = leitura.entDados("Digite o novo nome: ");
                    filaBanco.editar(antigo, novo);
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }
}