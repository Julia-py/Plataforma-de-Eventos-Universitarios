package controller;

import model.Evento;
import java.util.ArrayList;
import java.util.List;

public class EventoController {
    private List<Evento> eventos;
    private int proximoId;
    
    public EventoController() {
        this.eventos = new ArrayList<>();
        this.proximoId = 1;
    }
    
    // Método para adicionar um novo evento
    public boolean adicionarEvento(String nome, String descricao, String data, String local, int capacidade, double preco) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }
        
        Evento evento = new Evento(proximoId++, nome, descricao, data, local, capacidade, preco);
        eventos.add(evento);
        return true;
    }
    
    // Método para buscar um evento por ID
    public Evento buscarEventoPorId(int id) {
        for (Evento evento : eventos) {
            if (evento.getId() == id) {
                return evento;
            }
        }
        return null;
    }
    
    // Método para buscar eventos por nome
    public List<Evento> buscarEventosPorNome(String nome) {
        List<Evento> eventosEncontrados = new ArrayList<>();
        for (Evento evento : eventos) {
            if (evento.getNome().toLowerCase().contains(nome.toLowerCase())) {
                eventosEncontrados.add(evento);
            }
        }
        return eventosEncontrados;
    }
    
    // Método para listar todos os eventos
    public List<Evento> listarTodosEventos() {
        return new ArrayList<>(eventos);
    }
    
    // Método para atualizar um evento
    public boolean atualizarEvento(int id, String nome, String descricao, String data, String local, int capacidade, double preco) {
        Evento evento = buscarEventoPorId(id);
        if (evento != null) {
            evento.setNome(nome);
            evento.setDescricao(descricao);
            evento.setData(data);
            evento.setLocal(local);
            evento.setCapacidade(capacidade);
            evento.setPreco(preco);
            return true;
        }
        return false;
    }
    
    // Método para remover um evento
    public boolean removerEvento(int id) {
        Evento evento = buscarEventoPorId(id);
        if (evento != null) {
            eventos.remove(evento);
            return true;
        }
        return false;
    }
    
    // Método para obter a quantidade de eventos
    public int getQuantidadeEventos() {
        return eventos.size();
    }
}
