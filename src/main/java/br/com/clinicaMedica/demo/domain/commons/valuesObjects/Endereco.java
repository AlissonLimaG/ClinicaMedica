package br.com.clinicaMedica.demo.domain.commons.valuesObjects;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Embeddable
public class Endereco {

    private String cep;

    private String logradouro;

    private int numero;

    private String complemento;

    private String bairro;

    private String cidade;

    private String estado;

    public Endereco() {}

    public Endereco(String cep, String estado) {
        setCep(cep);
        setEstado(estado);
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setCep(String cep) {
        if(!cep.matches("[0-9]{5}-[0-9]{3}")){
            throw new IllegalArgumentException("CEP invalido");
        }
        this.cep = cep;
    }

    public void setEstado(String estado) {
        var estados = Set.of(
                "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA",
                "MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI", "RJ", "RN",
                "RS", "RO", "RR", "SC", "SP", "SE", "TO"
        );

        if(!estados.contains(estado)) throw new IllegalArgumentException("Estado invalido");

        this.estado = estado;
    }
}
