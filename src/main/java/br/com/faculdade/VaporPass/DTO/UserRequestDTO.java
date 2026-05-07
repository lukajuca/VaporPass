package br.com.faculdade.VaporPass.DTO;

import java.time.LocalDate;

// O Request precisa da senha e dos dados de criação
public record UserRequestDTO(
        String nome,
        LocalDate dataNascimento,
        String email,
        String senha,
        String nickname,
        String TipodeUsuario
) {}