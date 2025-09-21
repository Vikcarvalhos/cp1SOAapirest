package br.com.lojavirtualcp1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public class ProdutoRequestDTO {

    @NotBlank(message = "nome é obrigatório")
    private String nome;

    @NotNull(message = "preço é obrigatório")
    @Positive(message = "preço deve ser maior que 0")
    private BigDecimal preco;

    private String categoria;
    private String descricao;
    private Boolean ativo;

    public ProdutoRequestDTO() {}

    // getters e setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }
}