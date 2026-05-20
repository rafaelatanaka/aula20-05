package com.tc.aula2005.controller;

import com.tc.aula2005.model.Cliente;
import com.tc.aula2005.services.ClienteServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    ClienteServices services;

    @GetMapping
    public List<Cliente> listar() {
        return services.listar();
    }

    @PostMapping
    public Cliente salvar(@RequestBody Cliente cliente) {
        return services.salvar(cliente);
    }
}