package demo.bemmovel.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class BemMovel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private @Nullable Integer codigo;

    @NotBlank(message = "A descrição é obrigatória!")
    private String descricao;

    @NotNull(message = "O valor é obrigatório!")
    private Double valor;

    @NotNull(message = "A classificação é obrigatória!")
    @Enumerated(EnumType.STRING)
    private Classificacao classificacao;

    public BemMovel() {}

    public BemMovel(String descricao, Double valor, Classificacao classificacao) {
        this.descricao = descricao;
        this.valor = valor;
        this.classificacao = classificacao;
    }

    public BemMovel(Integer codigo, String descricao, Double valor, Classificacao classificacao) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.valor = valor;
        this.classificacao = classificacao;
    }
}