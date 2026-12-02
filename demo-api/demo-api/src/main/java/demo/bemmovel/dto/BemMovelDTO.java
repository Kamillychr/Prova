package demo.bemmovel.dto;

import demo.bemmovel.model.BemMovel;
import demo.bemmovel.model.Classificacao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BemMovelDTO {

    private Integer codigo;

    @NotBlank(message = "A descrição é obrigatória!")
    private String descricao;

    @NotNull(message = "O valor é obrigatório!")
    private Double valor;

    @NotNull(message = "A classificação é obrigatória!")
    private Classificacao classificacao;

    public BemMovelDTO(Integer codigo, String descricao, Double valor, Classificacao classificacao) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.valor = valor;
        this.classificacao = classificacao;
    }

    public static BemMovelDTO from(BemMovel bemMovel) {
        return new BemMovelDTO(bemMovel.getCodigo(), bemMovel.getDescricao(), bemMovel.getValor(), bemMovel.getClassificacao());
    }
}