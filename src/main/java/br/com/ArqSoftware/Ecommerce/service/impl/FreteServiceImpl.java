package br.com.ArqSoftware.Ecommerce.service.impl;


import br.com.ArqSoftware.Ecommerce.model.Endereco;
import br.com.ArqSoftware.Ecommerce.service.FreteService;
import org.springframework.stereotype.Service;

@Service
public class FreteServiceImpl implements FreteService {

    @Override
    public float calcularFrete(Endereco endereco) {
        return 0;
    }
}