package Encalpsulamento.Exemplos;

public class MSNMassagem {
    public void enviarMensagem(){
        validarConectadoInternet();
        System.out.println("enviando mensagem");
        salvarHistoricoMensagem();
    }
    public void receberMensagem(){
        System.out.println("recebendo mensagem");
        salvarHistoricoMensagem();
    }

    private void validarConectadoInternet(){
        System.out.println("validando se esta concetado a internet");
    }
    private void salvarHistoricoMensagem(){
        System.out.println("salvando historico de mensagem");
}}
