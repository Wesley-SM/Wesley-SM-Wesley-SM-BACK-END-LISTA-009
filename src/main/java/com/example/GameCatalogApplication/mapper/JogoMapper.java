package com.example.GameCatalogApplication.mapper;

import com.example.GameCatalogApplication.dto.JogoRequestDTO;
import com.example.GameCatalogApplication.dto.JogoResponseDTO;
import com.example.GameCatalogApplication.model.Jogo;
import org.springframework.stereotype.Component;

@Component
public class JogoMapper {

    public Jogo toEntity(JogoRequestDTO dto) {
        Jogo jogo = new Jogo();
        jogo.setTitulo(dto.titulo());
        jogo.setEstudio(dto.estudio());
        jogo.setAnoLancamento(dto.anoLancamento());
        jogo.setPreco(dto.preco());
        jogo.setDisponivel(dto.disponivel());
        return jogo;
    }

    public JogoResponseDTO toDTO(Jogo entity) {
        return new JogoResponseDTO(
                entity.getId(),
                entity.getTitulo(),
                entity.getEstudio(),
                entity.getAnoLancamento(),
                entity.getPreco(),
                entity.getDisponivel()
        );
    }
}
