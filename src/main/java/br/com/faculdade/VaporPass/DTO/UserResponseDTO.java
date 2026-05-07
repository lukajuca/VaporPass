package br.com.faculdade.VaporPass.DTO;

public record UserResponseDTO(
        Long id,
        String nome,
        String email,
        String nickname,
        String TipodeUsuario
) {}