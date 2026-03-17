package com.br.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.br.model.Automovel;
import com.br.service.AutomovelService;

@RestController
@RequestMapping("/automoveis")
public class AutomovelController {

    @Autowired
    private AutomovelService service;

    @GetMapping
    public List<Automovel> listar() {
        return service.listar();
    }

    @GetMapping("/{codigo}")
    public Automovel consultar(@PathVariable Long codigo) {
        return service.consultar(codigo);
    }

    @PostMapping
    public Automovel inserir(@RequestBody Automovel automovel) {
        return service.inserir(automovel);
    }
}