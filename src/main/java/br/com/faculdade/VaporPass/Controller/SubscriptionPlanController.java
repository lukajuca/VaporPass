package br.com.faculdade.VaporPass.Controller;

import br.com.faculdade.VaporPass.DTO.GameRequestDTO;
import br.com.faculdade.VaporPass.DTO.PlanRequestDTO;
import br.com.faculdade.VaporPass.Model.*;
import br.com.faculdade.VaporPass.Service.*;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/planos")
@RequiredArgsConstructor
public class SubscriptionPlanController {

    private final SubscriptionPlanService planService;

    @GetMapping("/cadastro")
    public String exibirFormularioPlano(Model model, HttpSession session) {
        User usuario = (User) session.getAttribute("usuarioLogado");

        if (usuario == null || usuario.getRole() != TipodeUsuario.ADMIN) {
            return "redirect:/home";
        }

        model.addAttribute("planoDTO", new PlanRequestDTO(null, null, null));
        return "cadastro-plano";
    }

    @PostMapping("/salvar")
    public String criarPlano(@ModelAttribute("planoDTO") PlanRequestDTO dto) {
        planService.criarPlano(dto);
        return "redirect:/planos/cadastro?sucesso=true";
    }
}