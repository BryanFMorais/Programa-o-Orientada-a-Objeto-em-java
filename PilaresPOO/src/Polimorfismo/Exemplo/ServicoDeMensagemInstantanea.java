package Polimorfismo.Exemplo;

 public abstract class ServicoDeMensagemInstantanea {
     public abstract void enviarMensagem();
     public abstract void receberMensagem();
     protected abstract void salvarHistorico();

     protected void validarConcetadoInternet(){
         System.out.println("validando se esta concectado a internet");
     }
 }
