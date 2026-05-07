package br.com.faculdade.VaporPass.DTO;

import java.time.LocalDate;

public record AssinaturaResponseDTO(
        Long id,
        LocalDate dataDeAssinatura,
        Long usuarioId,
        String tipoPlanoComprado) {}