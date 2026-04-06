package br.com.ArqSoftware.Ecommerce.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Pix.class, name = "pix"),
        @JsonSubTypes.Type(value = CartaoCredito.class, name = "cartao"),
        @JsonSubTypes.Type(value = Criptomoeda.class, name = "cripto")
})
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "pagamentos")
public abstract class Pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected float valor;
    protected String formaPagamento;
    protected String dataPagamento;

    public Pagamento() {
    }

    public abstract float calcularPagamento();

    public abstract boolean confirmarPagamento();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public float getValor() {
        return valor;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(String dataPagamento) {
        this.dataPagamento = dataPagamento;
    }
}