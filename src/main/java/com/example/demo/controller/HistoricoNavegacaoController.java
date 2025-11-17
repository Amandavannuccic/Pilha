package com.example.demo.controller;

import java.util.LinkedList;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Pagina;
import com.example.demo.service.HistoricoNavegacaoService;



@RestController
@RequestMapping("/historico")
public class HistoricoNavegacaoController {

    private final HistoricoNavegacaoService service;

    public HistoricoNavegacaoController(HistoricoNavegacaoService service) {
        this.service = service;
    }

    @PostMapping("/visitar")
    public String visitarPagina(@RequestParam String url) {
        service.visitarPagina(url);
        return "Página visitada: " + url;
    }

    @GetMapping("/atual")
    public Pagina paginaAtual() {
        return service.paginaAtual();
    }

    @GetMapping("/listar")
    public LinkedList<Pagina> listarHistorico() {
        return service.listarHistorico();
    }
}
