package br.com.faculdade.VaporPass.Service;

import br.com.faculdade.VaporPass.DTO.UserRequestDTO;
import br.com.faculdade.VaporPass.DTO.UserResponseDTO;
import br.com.faculdade.VaporPass.Model.TipodeUsuario;
import br.com.faculdade.VaporPass.Model.User;
import br.com.faculdade.VaporPass.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDTO salvarUsuario(UserRequestDTO dto) {
        User novoUser = new User();
        novoUser.setNome(dto.nome());
        novoUser.setDataNascimento(dto.dataNascimento());
        novoUser.setEmail(dto.email());
        novoUser.setSenha(dto.senha());
        novoUser.setNickname(dto.nickname());
        novoUser.setRole(TipodeUsuario.valueOf(TipodeUsuario.CLIENT.toString()));

        User userSalvo = userRepository.save(novoUser);

        return new UserResponseDTO(
                userSalvo.getId(),
                userSalvo.getNome(),
                userSalvo.getEmail(),
                userSalvo.getNickname(),
                userSalvo.getRole().toString()
        );
    }
    public User validarLogin(String email, String senha) {
        User user = userRepository.findByEmail(email);

        if (user != null && user.getSenha().equals(senha)) {
            return user;
        }
        return null;
    }

    public User tornarDesenvolvedor(Long idUsuario) {
        User user = userRepository.findById(idUsuario).orElse(null);
        if (user != null) {
            user.setRole(TipodeUsuario.DEVELOPER);
            return userRepository.save(user);
        }
        return null;
    }
    public User buscarPorId(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    public User atualizarAvatar(Long idUsuario, String novaUrlAvatar) {
        User user = userRepository.findById(idUsuario).orElse(null);
        if (user != null) {
            user.setUrlAvatar(novaUrlAvatar);
            return userRepository.save(user);
        }
        return null;
    }
}