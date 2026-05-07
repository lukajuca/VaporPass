package br.com.faculdade.VaporPass.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "tb_planos")
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipodePlano tipo;

    private Double preco;

    @Enumerated(EnumType.STRING)
    private NiveldeAcesso nivelConcedido;

}