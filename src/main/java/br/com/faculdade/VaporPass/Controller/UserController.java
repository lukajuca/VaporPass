package br.com.faculdade.VaporPass.Controller;

import br.com.faculdade.VaporPass.DTO.UserRequestDTO;
import br.com.faculdade.VaporPass.Model.TipodeUsuario;
import br.com.faculdade.VaporPass.Model.User;
import br.com.faculdade.VaporPass.Service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller // Mudamos para @Controller normal, seguindo a aula do Prof. Israel
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Método GET para abrir a página de cadastro
    @GetMapping("/cadastro")
    public String exibirFormularioCadastro(Model model) {
        // Mandamos um DTO vazio para a tela, para o Thymeleaf conseguir amarrar os campos (o th:field citado na aula)
        model.addAttribute("usuarioDTO", new UserRequestDTO(null, null, null, null, null, null));


        // Retorna o nome do arquivo HTML (cadastro-usuario.html)
        return "cadastro-usuario";
    }

    // Método POST para processar quando o usuário clica em "Salvar"
    @PostMapping("/salvar")
    public String salvarUsuario(@ModelAttribute("usuarioDTO") UserRequestDTO dto) {
        // Chama o service para salvar no H2 (a lógica do service continua idêntica!)
        userService.salvarUsuario(dto);

        // Redireciona para uma página de sucesso ou de volta pro formulário
        return "redirect:/login?sucesso=true";
    }

    @GetMapping("/perfil")
    public String meuPerfil(HttpSession session, Model model) {
        User usuario = (User) session.getAttribute("usuarioLogado");
        if (usuario == null) {
            return "redirect:/login"; // Se não estiver logado, chuta pro login
        }

        model.addAttribute("usuario", usuario);
        return "perfil"; // Chama o novo HTML
    }

    @PostMapping("/tornar-desenvolvedor")
    public String virarDev(HttpSession session) {
        User usuario = (User) session.getAttribute("usuarioLogado");

        if (usuario != null && usuario.getRole() == TipodeUsuario.CLIENT) {
            // Atualiza no banco de dados
            User usuarioAtualizado = userService.tornarDesenvolvedor(usuario.getId());

            // O SEGREDO: Atualiza a Sessão para o usuário não precisar relogar!
            session.setAttribute("usuarioLogado", usuarioAtualizado);
        }
        return "redirect:/usuarios/perfil?upgrade=true";
    }

    @PostMapping("/atualizar-avatar")
    public String trocarAvatar(@RequestParam String urlAvatar, HttpSession session) {
        User usuario = (User) session.getAttribute("usuarioLogado");

        if (usuario != null) {
            User usuarioAtualizado = userService.atualizarAvatar(usuario.getId(), urlAvatar);
            session.setAttribute("usuarioLogado", usuarioAtualizado); // Atualiza na sessão pro header mudar na hora!
        }

        return "redirect:/usuarios/perfil?avatarSalvo=true";
    }
}