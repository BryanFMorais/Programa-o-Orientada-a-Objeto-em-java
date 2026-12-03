package Abstração.Exemplos;

class MSNMensagem extends ServicoDeMensagemInstantanea {

     @Override
     public void enviarMensagem(){
          System.out.println("enviando pel MSN");
     }

     @Override
     public void receberMensagem(){
          System.out.println("recebendo pelo MSN");
     }

}
