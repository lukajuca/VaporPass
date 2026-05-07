package br.com.faculdade.VaporPass.DTO;

import br.com.faculdade.VaporPass.Model.NiveldeAcesso;

public record GameRequestDTO(
        String nome,
        String descricao,
        Double avaliacao,
        String urlCapa,
        String publisher,
        int classificacaoIndicativa,
        NiveldeAcesso nivel) {
}
