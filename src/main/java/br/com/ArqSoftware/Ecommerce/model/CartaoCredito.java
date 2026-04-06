package br.com.ArqSoftware.Ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pagamentos_cartao")
public class CartaoCredito extends Pagamento {

    private String bandeira;
    private int parcelas;

    public CartaoCredito() {
    }

    @Override
    public float calcularPagamento() {
        return 0;
    }

    @Override
    public boolean confirmarPagamento() {
        return false;
    }

    public String getBandeira() {
        return bandeira;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }

    public int getParcelas() {
        return parcelas;
    }

    public void setParcelas(int parcelas) {
        this.parcelas = parcelas;
    }
}