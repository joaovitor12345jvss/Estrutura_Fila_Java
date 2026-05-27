import java.util.LinkedList;
import java.util.Queue;

public class ExemploFila {
    public static void main(String[] args) {
        // Criando uma fila de Strings
        Queue<String> filaBanco = new LinkedList<>();
        Leitura leitura = new Leitura();

        //Loop de Menu
        int opc = 5;
        while (opc != 0) {
            System.out.println("------------------------------");
            System.out.println("1 - Cadastrar cliente\n2 - Mostrar Fila\n3 - Atender proximo\n4 - Visualizar proximo\n5 - Limpar fila\n6 - Editar cliente\n0 - SAIR\n");
            
            try {
                opc = Integer.parseInt(leitura.entDados("Selecione: "));
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite apenas os numeros das opcoes.");
                opc = 99; // Mantém o loop rodando
                continue;
            }

            switch (opc) {
                case 1: // adiciona cliente
                    String cliente = leitura.entDados("Digite o nome do cliente: ");
                    cadastraFila(filaBanco, cliente);
                    break;
                case 2: // mostra fila
                    mostraFila(filaBanco);
                    break;
                case 3: // atende/remove cliente
                    atendeCliente(filaBanco);
                    break;
                case 4: // visualisa o proximo cliente
                    proximoCliente(filaBanco);
                    break;
                case 5: // limpa a fila
                    limpaFila(filaBanco);
                    break;
                case 6: // edita a fila
                    String clienteAntigo = leitura.entDados("Digite o nome do cliente que deseja editar: ");
                    String clienteNovo = leitura.entDados("Digite o novo nome: ");
                    editaFila(filaBanco, clienteAntigo, clienteNovo);
                    break;
                case 0: // sai do programa
                    System.out.println("Encerrando o programa...");
                    break;
                default: // opcao invalida
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    //============================================================================
    //Metodos para usar a FILA

    // Inserção
    public static void cadastraFila(Queue<String> filaBanco, String cliente) {
        filaBanco.add(cliente);
        System.out.println("Cliente [" + cliente + "] entrou na fila.");
    }

    // Exclusão
    public static void atendeCliente(Queue<String> filaBanco) {
        System.out.println("------------------------------");
        if (filaBanco.isEmpty()) {
            System.out.println("A fila ja esta vazia. Nenhum cliente para atender.");
        } else {
            String prox = filaBanco.poll();
            System.out.println("O cliente [" + prox + "] foi atendido e removido da fila.");
        }
    }

    // Percorrimento
    public static void mostraFila(Queue<String> filaBanco) {
        System.out.println("------------------------------");
        if (filaBanco.isEmpty()) {
            System.out.println("Fila atual: Vazia.");
        } else {
            System.out.println("Percorrendo a fila atual:");
            int posicao = 1;
            // O laço for-each simula o percorrimento elemento por elemento
            for (String cliente : filaBanco) {
                System.out.println(posicao + "º da fila: " + cliente);
                posicao++;
            }
        }
    }

    // Exclusão em massa
    public static void limpaFila(Queue<String> filaBanco) {
        System.out.println("------------------------------");
        filaBanco.clear();
        System.out.println("Fila limpa.");
    }

    // Leitura
    public static void proximoCliente(Queue<String> filaBanco) {
        System.out.println("------------------------------");
        if (filaBanco.isEmpty()) {
            System.out.println("A fila esta vazia. Nao ha proximo cliente.");
        } else {
            String prox = filaBanco.peek();
            System.out.println("O proximo cliente sera [" + prox + "].");
        }
    }

    // Edição
    public static void editaFila(Queue<String> filaBanco, String clienteAntigo, String clienteNovo) {
        System.out.println("------------------------------");
        // Convertendo a Fila para LinkedList temporariamente para permitir edição no meio da estrutura
        LinkedList<String> listaTemporaria = (LinkedList<String>) filaBanco;
        
        int index = listaTemporaria.indexOf(clienteAntigo); // Busca a posição do cliente
        
        if (index != -1) {
            listaTemporaria.set(index, clienteNovo); // Substitui (Edita)
            System.out.println("Cliente editado com sucesso de [" + clienteAntigo + "] para [" + clienteNovo + "].");
        } else {
            System.out.println("Cliente [" + clienteAntigo + "] nao encontrado na fila.");
        }
    }
}