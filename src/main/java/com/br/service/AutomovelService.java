package com.br.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.br.model.Automovel;
import com.br.repository.AutomovelRepository;

@Service
public class AutomovelService {

    @Autowired
    private AutomovelRepository repository;

    public List<Automovel> listar() {
        return repository.findAll();
    }

    public Automovel consultar(Long codigo) {
        return repository.findById(codigo).orElse(null);
    }

    public Automovel inserir(Automovel automovel) {
        return repository.save(automovel);
    }
}