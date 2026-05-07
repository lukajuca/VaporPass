package br.com.faculdade.VaporPass.Service;

import br.com.faculdade.VaporPass.DTO.PlanRequestDTO;
import br.com.faculdade.VaporPass.DTO.PlanResponseDTO;
import br.com.faculdade.VaporPass.Model.SubscriptionPlan;
import br.com.faculdade.VaporPass.Repository.SubscriptionPlanRepository;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionPlanService {

    private final SubscriptionPlanRepository planRepository;

    public SubscriptionPlanService(SubscriptionPlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public PlanResponseDTO criarPlano(PlanRequestDTO dto) {
        SubscriptionPlan plano = new SubscriptionPlan();
        plano.setTipo(dto.tipo());
        plano.setPreco(dto.preco());
        plano.setNivelConcedido(dto.nivelConcedido());

        SubscriptionPlan planoSalvo = planRepository.save(plano);

        return new PlanResponseDTO(
                planoSalvo.getId(),
                planoSalvo.getTipo(),
                planoSalvo.getPreco(),
                planoSalvo.getNivelConcedido()
        );
    }
    public java.util.List<PlanResponseDTO> listarTodos() {
        return planRepository.findAll().stream()
                .map(plano -> new PlanResponseDTO(
                        plano.getId(),
                        plano.getTipo(),
                        plano.getPreco(),
                        plano.getNivelConcedido()
                )).toList();
    }
}
