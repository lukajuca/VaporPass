package br.com.faculdade.VaporPass.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
    @Table(name = "tb_games")
    public class Game {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String nome;
        private String descricao;
        private Double avaliacao;
        private String urlCapa;
        private String publisher;
        private int classificacaoIndicativa;

        @Enumerated(EnumType.STRING)
        private NiveldeAcesso nivel;

    }
