package br.com.faculdade.VaporPass.Controller;

import br.com.faculdade.VaporPass.Model.Assinatura;
import br.com.faculdade.VaporPass.Model.User;
import br.com.faculdade.VaporPass.Service.GameService;
import br.com.faculdade.VaporPass.Service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import lombok.*;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@Getter
@Setter
@RequiredArgsConstructor
public class HomeController {

    private final GameService gameService;
    private final UserService userService;

    @GetMapping("/login")
    public String telaLogin() {
        return "login";
    }

    // Agora o POST recebe os inputs do HTML pelo @RequestParam
    @PostMapping("/login")
    public String processarLogin(@RequestParam String email, @RequestParam String senha, HttpSession session) {

        User usuarioLogado = userService.validarLogin(email, senha);

        if (usuarioLogado != null) {
            // Guarda o usuário na sessão! O servidor agora sabe quem ele é.
            session.setAttribute("usuarioLogado", usuarioLogado);
            return "redirect:/home";
        } else {
            return "redirect:/login?erro=true";
        }
    }

    @GetMapping("/home")
    public String telaPrincipal(Model model, HttpSession session) {
        model.addAttribute("jogos", gameService.listarTodos());

        User usuarioLogado = (User) session.getAttribute("usuarioLogado");
        int nivelUsuarioOrdinal = -1;
        String nomePlanoAtual = "Sem Plano Ativo"; // Texto que vai aparecer no header

        if (usuarioLogado != null) {
            User userBanco = userService.buscarPorId(usuarioLogado.getId());
            if (userBanco != null && userBanco.getHistoricoAssinaturas() != null) {
                for (var assinatura : userBanco.getHistoricoAssinaturas()) {
                    int ordinalPlano = assinatura.getPlano().getNivelConcedido().ordinal();
                    if (ordinalPlano > nivelUsuarioOrdinal) {
                        nivelUsuarioOrdinal = ordinalPlano;
                        // Salva o nome do plano para exibir
                        nomePlanoAtual = "Plano " + assinatura.getPlano().getNivelConcedido().name();
                    }
                }
            }
        }

        model.addAttribute("nivelUsuario", nivelUsuarioOrdinal);
        model.addAttribute("nomePlanoAtual", nomePlanoAtual); // Manda pro HTML

        return "home";
    }
}