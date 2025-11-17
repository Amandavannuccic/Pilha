package com.example.demo.service;

import java.util.LinkedList;

import org.springframework.stereotype.Service;

import com.example.demo.model.Pagina;

@Service
public class HistoricoNavegacaoService {

    private final LinkedList<Pagina> historico = new LinkedList<>();

    public void visitarPagina(String url) {
        historico.add(new Pagina(url));
    }

    public Pagina paginaAtual() {
        if (historico.isEmpty()) {
            return null;
        }
        return historico.getLast();
    }

    public LinkedList<Pagina> listarHistorico() {
        return historico;
    }

    public LinkedList<Pagina> getHistorico() {
        return historico;
    }
}
