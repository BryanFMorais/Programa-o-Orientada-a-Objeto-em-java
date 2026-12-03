package PilaresPoo.exemplo.autodromo;

public class Autodromo {
    public static void main(String[] args) {
        Carro marea = new Carro();
        marea.setChassi("9364");
        //marea.ligar();

        Moto R15 = new Moto();
        R15.setChassi("8374");
        //R15.ligar();


        Veiculo coringa = R15;

        coringa.ligar();

    }

}
