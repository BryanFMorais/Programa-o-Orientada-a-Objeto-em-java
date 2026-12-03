package Polimorfismo.Exemplo;

 public class FacebookMesenger extends ServicoDeMensagemInstantanea {

     @Override
     public void enviarMensagem() {
         validarConcetadoInternet();
         System.out.println("enviando pelo facebook");
     }

     @Override
     public void receberMensagem() {
         System.out.println("recebendo pelo facebook");
     }

     @Override
     protected void salvarHistorico() {
     }


 }

