package br.com.faculdade.VaporPass.Service;

import br.com.faculdade.VaporPass.DTO.*;
import br.com.faculdade.VaporPass.Model.*;
import br.com.faculdade.VaporPass.Repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDate;


@Service
public class AssinaturaService {

    private final AssinaturaRepository assinaturaRepository;
    private final UserRepository userRepository;
    private final SubscriptionPlanRepository planRepository;

    public AssinaturaService(AssinaturaRepository assinaturaRepository, UserRepository userRepository, SubscriptionPlanRepository planRepository) {
        this.assinaturaRepository = assinaturaRepository;
        this.userRepository = userRepository;
        this.planRepository = planRepository;
    }

    public AssinaturaResponseDTO realizarAssinatura(AssinaturaRequestDTO dto) {
        User usuario = userRepository.findById(dto.usuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        SubscriptionPlan plano = planRepository.findById(dto.planoId())
                .orElseThrow(() -> new RuntimeException("Plano não encontrado"));

        Assinatura novaAssinatura = new Assinatura();
        novaAssinatura.setUsuario(usuario);
        novaAssinatura.setPlano(plano);
        novaAssinatura.setNumCartao(dto.numCartao());
        novaAssinatura.setNomeCartao(dto.nomeCartao());
        novaAssinatura.setCvv(dto.cvv());
        novaAssinatura.setDataVencimento(dto.dataVencimento());
        novaAssinatura.setDataDeAssinatura(LocalDate.now());
        novaAssinatura.setDataDoPagamento(LocalDate.now());

        Assinatura salva = assinaturaRepository.save(novaAssinatura);

        return new AssinaturaResponseDTO(
                salva.getId(),
                salva.getDataDeAssinatura(),
                salva.getUsuario().getId(),
                salva.getPlano().getTipo().name()
        );
    }
}