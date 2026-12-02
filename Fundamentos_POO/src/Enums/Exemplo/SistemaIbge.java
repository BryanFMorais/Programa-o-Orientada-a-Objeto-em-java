package Enums.Exemplo;

public class SistemaIbge {
    public static void main(String[] args) {

        for (EstadoBrasileiro e: EstadoBrasileiro.values()){
            //System.out.println(e.getSilga() + " - "+ e.getNome());
        }

        EstadoBrasileiro eb = EstadoBrasileiro.ESPIRITO_SANTO;
        System.out.println(eb.getNome());
        System.out.println(eb.getSilga());
        System.out.println(eb.getCodigoIbge());
        System.out.println(eb.getNomeMaiusculo());

    }

}
