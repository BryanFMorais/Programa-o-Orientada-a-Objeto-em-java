package Herança.Exemplos;

 class ServicoDeMensagemInstantanea {
     public void enviarMensagem(){
         //primeiro confirma se esta concetado a internet
         validarConectadoInternet();
         System.out.println("enviando mensagem pelo facebook");
         //depois de enviada, salva o historico da mensagem
         salvarHistoricoMensagem();
     }
     public void receberMensagem(){
         System.out.println("recebendo mensagem pelo facebook");
         salvarHistoricoMensagem();
     }

     private void validarConectadoInternet(){
         System.out.println("validando se esta concetado a internet");
     }
     private void salvarHistoricoMensagem(){
         System.out.println("salvando historico de mensagem");
     }


}
