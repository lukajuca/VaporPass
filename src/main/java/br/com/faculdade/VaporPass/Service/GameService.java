package br.com.faculdade.VaporPass.Service;

import br.com.faculdade.VaporPass.DTO.GameRequestDTO;
import br.com.faculdade.VaporPass.DTO.GameResponseDTO;
import br.com.faculdade.VaporPass.Model.Game;
import br.com.faculdade.VaporPass.Repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public GameResponseDTO salvarJogo(GameRequestDTO dto) {
        Game jogo = new Game();
        jogo.setNome(dto.nome());
        jogo.setDescricao(dto.descricao());
        jogo.setAvaliacao(dto.avaliacao());
        jogo.setUrlCapa(dto.urlCapa());
        jogo.setPublisher(dto.publisher());
        jogo.setClassificacaoIndicativa(dto.classificacaoIndicativa());
        jogo.setNivel(dto.nivel());

        Game jogoSalvo = gameRepository.save(jogo);

        return new GameResponseDTO(
                jogoSalvo.getId(),
                jogoSalvo.getNome(),
                jogoSalvo.getDescricao(),
                jogoSalvo.getNivel(),
                jogoSalvo.getUrlCapa()
        );
    }

    public List<GameResponseDTO> listarTodos() {
        return gameRepository.findAll().stream()
                .map(jogo -> new GameResponseDTO(
                        jogo.getId(),
                        jogo.getNome(),
                        jogo.getDescricao(),
                        jogo.getNivel(),
                        jogo.getUrlCapa()
                )).toList();
    }
}