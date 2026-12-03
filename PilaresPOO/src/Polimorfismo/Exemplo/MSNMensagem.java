package Polimorfismo.Exemplo;

public class MSNMensagem extends ServicoDeMensagemInstantanea {

     @Override
     public void enviarMensagem(){
          validarConcetadoInternet();
          System.out.println("enviando pel MSN");
     }

     @Override
     public void receberMensagem(){
          System.out.println("recebendo pelo MSN");
     }
     @Override
     protected void salvarHistorico() {
     }

}
