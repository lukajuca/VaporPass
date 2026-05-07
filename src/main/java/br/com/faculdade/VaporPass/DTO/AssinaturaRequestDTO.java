package br.com.faculdade.VaporPass.DTO;

import java.time.LocalDate;

public record AssinaturaRequestDTO(
        Long usuarioId,
        Long planoId,
        String numCartao,
        String nomeCartao,
        String cvv,
        LocalDate dataVencimento) {}