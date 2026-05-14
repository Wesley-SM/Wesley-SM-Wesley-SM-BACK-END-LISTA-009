package com.example.GameCatalogApplication.dto;

public record JogoResponseDTO(Long id, String titulo, String estudio, Integer anoLancamento, Double preco, Boolean disponivel) {}