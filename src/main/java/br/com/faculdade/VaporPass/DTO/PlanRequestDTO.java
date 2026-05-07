package br.com.faculdade.VaporPass.DTO;

import br.com.faculdade.VaporPass.Model.TipodePlano;
import br.com.faculdade.VaporPass.Model.NiveldeAcesso;

public record PlanRequestDTO(
        TipodePlano tipo,
        Double preco,
        NiveldeAcesso nivelConcedido) {}
