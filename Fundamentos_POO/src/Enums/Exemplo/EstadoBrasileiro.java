package Enums.Exemplo;

import java.util.Locale;

//para ser usado em toda a aplicação
public enum EstadoBrasileiro {
    SAO_PAULO ("SP","São Paulo",35),
    RIO_JANEIRO ("RJ","Rio de Janeiro",33),
    PIAUI ("PI","Piauí",22),
    ESPIRITO_SANTO("ES", "Espirito Santo",32),
    MARANHAO ("MA","Maranhão",21);


    private String nome;
    private String silga;
    private int codigoIbge;

    private EstadoBrasileiro(String silga, String nome, int codigoIbge){
        this.silga = silga;
        this.nome = nome;
        this.codigoIbge = codigoIbge;
    }

    public String getNome() {
        return nome;
    }

    public String getSilga() {
        return silga;
    }

    public int getCodigoIbge(){
        return codigoIbge;
    }

    public String getNomeMaiusculo(){
        return nome.toUpperCase();
    }


}
