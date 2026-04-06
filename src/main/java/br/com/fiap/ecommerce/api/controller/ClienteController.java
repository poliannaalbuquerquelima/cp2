package br.com.fiap.ecommerce.api.controller;

import br.com.fiap.ecommerce.api.cliente.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("cliente")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    @PostMapping
    public void cadastrarCategoria(@RequestBody @Valid DadosCadastroCliente dados) {
        clienteRepository.save(new Cliente(dados));
    }

    @GetMapping
    public List<DadosListagemCliente> listarClientes() {
        return clienteRepository.findAll()
                .stream()
                .map(DadosListagemCliente::new)
                .toList();


    }
}
