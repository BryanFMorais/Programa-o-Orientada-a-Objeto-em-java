package Abstração.Exemplos;

class ComputerPedroca {

    public static void main(String[] args) {

        //abrindo o MSN Messenger
        MSNMensagem msn = new MSNMensagem();
        FacebookMesenger face = new FacebookMesenger();
        Telegram telegram = new Telegram();

        System.out.println("MSN");
        msn.enviarMensagem();
        msn.receberMensagem();
        System.out.println(" ");

        System.out.println("Face");
        face.enviarMensagem();
        face.receberMensagem();
        System.out.println(" ");

        System.out.println("telgram");
        telegram.enviarMensagem();
        telegram.receberMensagem();



}}

