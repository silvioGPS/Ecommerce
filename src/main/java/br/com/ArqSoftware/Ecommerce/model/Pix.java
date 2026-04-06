package br.com.ArqSoftware.Ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pagamentos_pix")
public class Pix extends Pagamento {

    private String chavePix;
    private String qrCode;

    public Pix() {
    }

    @Override
    public float calcularPagamento() {
        return 0;
    }

    @Override
    public boolean confirmarPagamento() {
        return false;
    }

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }
}