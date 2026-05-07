package br.com.faculdade.VaporPass.Controller;

import br.com.faculdade.VaporPass.DTO.AssinaturaRequestDTO;
import br.com.faculdade.VaporPass.Model.User;
import br.com.faculdade.VaporPass.Service.AssinaturaService;
import br.com.faculdade.VaporPass.Service.SubscriptionPlanService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/assinaturas")
public class AssinaturaController {

    private final AssinaturaService assinaturaService;
    private final SubscriptionPlanService planService;

    public AssinaturaController(AssinaturaService assinaturaService, SubscriptionPlanService planService) {
        this.assinaturaService = assinaturaService;
        this.planService = planService;
    }

    @GetMapping("/nova")
    public String exibirFormularioAssinatura(Model model, HttpSession session) {
        User usuarioLogado = (User) session.getAttribute("usuarioLogado");
        if (usuarioLogado == null) return "redirect:/login";

        // Manda os planos pro HTML criar o <select>
        model.addAttribute("planos", planService.listarTodos());
        return "nova-assinatura";
    }

    @PostMapping("/salvar")
    public String assinar(@ModelAttribute("assinaturaDTO") AssinaturaRequestDTO dto, HttpSession session) {
        User usuarioLogado = (User) session.getAttribute("usuarioLogado");

        // Monta o DTO com segurança: força o ID do usuário da sessão e pega o plano, ignorando IDs falsos
        AssinaturaRequestDTO dtoSeguro = new AssinaturaRequestDTO(
                usuarioLogado.getId(),
                dto.planoId(),
                dto.numCartao(),
                dto.nomeCartao(),
                dto.cvv(),
                dto.dataVencimento()
        );

        assinaturaService.realizarAssinatura(dtoSeguro);

        return "redirect:/home?assinaturaSucesso=true";
    }
}