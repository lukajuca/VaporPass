package br.com.faculdade.VaporPass.Repository;

import br.com.faculdade.VaporPass.Model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {}