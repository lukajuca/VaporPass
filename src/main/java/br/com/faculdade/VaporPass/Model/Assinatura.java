package br.com.faculdade.VaporPass.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "tb_assinaturas")
public class Assinatura {

    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    private LocalDate dataDoPagamento;
    @Setter
    @Getter
    private LocalDate dataDeAssinatura;
    @Setter
    @Getter
    private String numCartao;
    @Setter
    @Getter
    private String nomeCartao;
    @Setter
    @Getter
    private String cvv;
    @Setter
    @Getter
    private LocalDate dataVencimento;

    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "plano_id")
    private SubscriptionPlan plano;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public User getUsuario() {
        return user;
    }

    public void setUsuario(User usuario) {
        this.user = usuario;
    }
}