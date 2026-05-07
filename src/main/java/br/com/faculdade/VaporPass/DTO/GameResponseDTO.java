package br.com.faculdade.VaporPass.DTO;

import br.com.faculdade.VaporPass.Model.NiveldeAcesso;

public record GameResponseDTO(
        Long id,
        String nome,
        String descricao,
        NiveldeAcesso nivel,
        String urlCapa) {}