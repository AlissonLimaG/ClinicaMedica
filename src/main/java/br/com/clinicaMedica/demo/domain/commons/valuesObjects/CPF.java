package br.com.clinicaMedica.demo.domain.commons.valuesObjects;

public class CPF {

    private String numero;

    public CPF(String numeroCpf) {
        if (!numeroCpf.matches("[0-9]{3}\\.[0-9]{3}\\.[0-9]{3}-[0-9]{2}")) {
            throw new IllegalArgumentException("CPF invalido");
        }
        this.numero = numeroCpf;
    }

    public String getNumero() {
        return numero;
    }
}
