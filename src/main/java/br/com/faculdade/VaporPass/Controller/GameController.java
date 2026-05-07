package br.com.faculdade.VaporPass.Controller;

import br.com.faculdade.VaporPass.DTO.GameRequestDTO;
import br.com.faculdade.VaporPass.Model.TipodeUsuario;
import br.com.faculdade.VaporPass.Model.User;
import br.com.faculdade.VaporPass.Service.GameService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/jogos")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @GetMapping("/cadastro")
    public String exibirFormularioJogo(Model model, HttpSession session) {
        User usuario = (User) session.getAttribute("usuarioLogado");

        if (usuario == null || (usuario.getRole() != TipodeUsuario.ADMIN && usuario.getRole() != TipodeUsuario.DEVELOPER)) {
            return "redirect:/home";
        }

        model.addAttribute("gameDTO", new GameRequestDTO(null, null, null, null, null, 0, null));
        return "cadastro-jogo";
    }

    @PostMapping("/salvar")
    public String cadastrarJogo(@ModelAttribute("gameDTO") GameRequestDTO dto) {
        gameService.salvarJogo(dto);
        return "redirect:/jogos/cadastro?sucesso=true";
    }
}