package com.example.GameCatalogApplication.controller;



import com.example.GameCatalogApplication.dto.JogoRequestDTO;
import com.example.GameCatalogApplication.dto.JogoResponseDTO;
import com.example.GameCatalogApplication.mapper.JogoMapper;
import com.example.GameCatalogApplication.model.Jogo;
import com.example.GameCatalogApplication.repository.JogoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jogos")
public class JogoController {

    @Autowired
    private JogoRepository repository;

    @Autowired
    private JogoMapper mapper;

    @PostMapping
    public JogoResponseDTO cadastrar(@RequestBody JogoRequestDTO dto) {
        // O Mapper transforma o DTO que veio do cliente em uma Entidade para o Banco
        Jogo jogo = mapper.toEntity(dto);
        // O Repository salva no banco, e o Mapper transforma de volta para mandar pro cliente
        return mapper.toDTO(repository.save(jogo));
    }

    @GetMapping
    public List<JogoResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(mapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public JogoResponseDTO buscarPorId(@PathVariable Long id) {
        Jogo jogo = repository.findById(id).orElseThrow();
        return mapper.toDTO(jogo);
    }
}