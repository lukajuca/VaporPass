package br.com.faculdade.VaporPass.Repository;

import br.com.faculdade.VaporPass.Model.Assinatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssinaturaRepository extends JpaRepository<Assinatura, Long>{}