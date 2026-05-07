package br.com.faculdade.VaporPass.DTO;

import br.com.faculdade.VaporPass.Model.TipodePlano;
import br.com.faculdade.VaporPass.Model.NiveldeAcesso;

public record PlanResponseDTO(
        Long id,
        TipodePlano tipo,
        Double preco,
        NiveldeAcesso nivelConcedido) {}