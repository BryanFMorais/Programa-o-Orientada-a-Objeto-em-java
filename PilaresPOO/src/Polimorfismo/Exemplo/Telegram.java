package Polimorfismo.Exemplo;

public class Telegram extends ServicoDeMensagemInstantanea {

    @Override
    public void enviarMensagem(){
        validarConcetadoInternet();
        System.out.println("enviando pelo telegram");
    }

    @Override
    public void receberMensagem() {

        System.out.println("recebendo pelo telegram");
    }

    @Override
    protected void salvarHistorico() {
    }

}
