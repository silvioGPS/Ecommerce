package br.com.ArqSoftware.Ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pagamentos_cripto")
public class Criptomoeda extends Pagamento {

    private String enderecoCarteira;
    private String moedaTipo;

    public Criptomoeda() {
    }

    @Override
    public float calcularPagamento() {
        return 0;
    }

    @Override
    public boolean confirmarPagamento() {
        return false;
    }

    public String getEnderecoCarteira() {
        return enderecoCarteira;
    }

    public void setEnderecoCarteira(String enderecoCarteira) {
        this.enderecoCarteira = enderecoCarteira;
    }

    public String getMoedaTipo() {
        return moedaTipo;
    }

    public void setMoedaTipo(String moedaTipo) {
        this.moedaTipo = moedaTipo;
    }
}