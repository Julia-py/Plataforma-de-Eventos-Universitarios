package view;

import controller.EventoController;
import model.Evento;
import java.util.List;
import java.util.Scanner;

public class MainView {
    private EventoController eventoController;
    private Scanner scanner;
    
    public MainView() {
        this.eventoController = new EventoController();
        this.scanner = new Scanner(System.in);
    }
    
    public void iniciar() {
        System.out.println("=== Sistema JuntaAê - Gestão de Eventos Universitários ===");
        
        boolean continuar = true;
        while (continuar) {
            exibirMenu();
            int opcao = lerOpcao();
            continuar = processarOpcao(opcao);
        }
        
        scanner.close();
        System.out.println("Obrigado por usar o JuntaAê!");
    }
    
    private void exibirMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Cadastrar Evento");
        System.out.println("2. Listar Eventos");
        System.out.println("3. Buscar Evento por Nome");
        System.out.println("4. Atualizar Evento");
        System.out.println("5. Remover Evento");
        System.out.println("6. Estatísticas");
        System.out.println("7. Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    private int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private boolean processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                cadastrarEvento();
                break;
            case 2:
                listarEventos();
                break;
            case 3:
                buscarEventoPorNome();
                break;
            case 4:
                atualizarEvento();
                break;
            case 5:
                removerEvento();
                break;
            case 6:
                exibirEstatisticas();
                break;
            case 7:
                return false;
            default:
                System.out.println("Opção inválida! Tente novamente.");
        }
        return true;
    }
    
    private void cadastrarEvento() {
        System.out.println("\n--- CADASTRAR EVENTO ---");
        
        System.out.print("Nome do evento: ");
        String nome = scanner.nextLine();
        
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        
        System.out.print("Data (DD/MM/AAAA): ");
        String data = scanner.nextLine();
        
        System.out.print("Local: ");
        String local = scanner.nextLine();
        
        System.out.print("Capacidade: ");
        int capacidade = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Preço: R$ ");
        double preco = Double.parseDouble(scanner.nextLine());
        
        if (eventoController.adicionarEvento(nome, descricao, data, local, capacidade, preco)) {
            System.out.println("Evento cadastrado com sucesso!");
        } else {
            System.out.println("Erro ao cadastrar evento. Verifique os dados informados.");
        }
    }
    
    private void listarEventos() {
        System.out.println("\n--- LISTA DE EVENTOS ---");
        List<Evento> eventos = eventoController.listarTodosEventos();
        
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
        } else {
            for (Evento evento : eventos) {
                System.out.println(evento);
                System.out.println("---");
            }
        }
    }
    
    private void buscarEventoPorNome() {
        System.out.println("\n--- BUSCAR EVENTO POR NOME ---");
        System.out.print("Digite o nome do evento: ");
        String nome = scanner.nextLine();
        
        List<Evento> eventos = eventoController.buscarEventosPorNome(nome);
        
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento encontrado com esse nome.");
        } else {
            System.out.println("Eventos encontrados:");
            for (Evento evento : eventos) {
                System.out.println(evento);
                System.out.println("---");
            }
        }
    }
    
    private void atualizarEvento() {
        System.out.println("\n--- ATUALIZAR EVENTO ---");
        System.out.print("Digite o ID do evento a ser atualizado: ");
        int id = Integer.parseInt(scanner.nextLine());
        
        Evento evento = eventoController.buscarEventoPorId(id);
        if (evento == null) {
            System.out.println("Evento não encontrado.");
            return;
        }
        
        System.out.println("Evento atual: " + evento);
        System.out.println("Digite os novos dados (deixe em branco para manter o valor atual):");
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        if (nome.isEmpty()) nome = evento.getNome();
        
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        if (descricao.isEmpty()) descricao = evento.getDescricao();
        
        System.out.print("Data: ");
        String data = scanner.nextLine();
        if (data.isEmpty()) data = evento.getData();
        
        System.out.print("Local: ");
        String local = scanner.nextLine();
        if (local.isEmpty()) local = evento.getLocal();
        
        System.out.print("Capacidade: ");
        String capacidadeStr = scanner.nextLine();
        int capacidade = capacidadeStr.isEmpty() ? evento.getCapacidade() : Integer.parseInt(capacidadeStr);
        
        System.out.print("Preço: ");
        String precoStr = scanner.nextLine();
        double preco = precoStr.isEmpty() ? evento.getPreco() : Double.parseDouble(precoStr);
        
        if (eventoController.atualizarEvento(id, nome, descricao, data, local, capacidade, preco)) {
            System.out.println("Evento atualizado com sucesso!");
        } else {
            System.out.println("Erro ao atualizar evento.");
        }
    }
    
    private void removerEvento() {
        System.out.println("\n--- REMOVER EVENTO ---");
        System.out.print("Digite o ID do evento a ser removido: ");
        int id = Integer.parseInt(scanner.nextLine());
        
        Evento evento = eventoController.buscarEventoPorId(id);
        if (evento == null) {
            System.out.println("Evento não encontrado.");
            return;
        }
        
        System.out.println("Evento a ser removido: " + evento);
        System.out.print("Tem certeza que deseja remover este evento? (s/n): ");
        String confirmacao = scanner.nextLine();
        
        if (confirmacao.toLowerCase().equals("s") || confirmacao.toLowerCase().equals("sim")) {
            if (eventoController.removerEvento(id)) {
                System.out.println("Evento removido com sucesso!");
            } else {
                System.out.println("Erro ao remover evento.");
            }
        } else {
            System.out.println("Operação cancelada.");
        }
    }
    
    private void exibirEstatisticas() {
        System.out.println("\n--- ESTATÍSTICAS ---");
        System.out.println("Total de eventos cadastrados: " + eventoController.getQuantidadeEventos());
    }
}
