package br.com.faculdade.VaporPass.Model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "tb_users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private LocalDate dataNascimento;

    private String email;

    private String senha;

    private String urlAvatar;

    private String nickname;

    @Enumerated(EnumType.STRING)
    private TipodeUsuario role;

    @OneToMany(mappedBy = "user")
    private List<Assinatura> historicoAssinaturas;
}