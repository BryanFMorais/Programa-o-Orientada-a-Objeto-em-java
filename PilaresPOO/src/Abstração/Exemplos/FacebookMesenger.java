package Abstração.Exemplos;

class FacebookMesenger extends ServicoDeMensagemInstantanea {

    @Override
    public void enviarMensagem(){
        System.out.println("enviando pelo facebook");
    }

    @Override
    public void receberMensagem(){
        System.out.println("recebendo pelo facebook");
    }



    }

