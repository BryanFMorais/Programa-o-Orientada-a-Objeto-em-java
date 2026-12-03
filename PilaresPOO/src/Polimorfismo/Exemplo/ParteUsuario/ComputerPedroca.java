package Polimorfismo.Exemplo.ParteUsuario;

import Polimorfismo.Exemplo.FacebookMesenger;
import Polimorfismo.Exemplo.MSNMensagem;
import Polimorfismo.Exemplo.ServicoDeMensagemInstantanea;
import Polimorfismo.Exemplo.Telegram;

class ComputerPedroca {

    public static void main(String[] args) {
        ServicoDeMensagemInstantanea smi = null;
        /*
        Não se sabe qual app
        mas qualquer um devera enviar e receber mensagem
         */
        String appEscolhido = "tElEgRam";

        if(appEscolhido.equalsIgnoreCase("msn")){
            smi = new MSNMensagem();
        }
        else if (appEscolhido.equalsIgnoreCase("facebook")){
            smi = new FacebookMesenger();
        }
        else if (appEscolhido.equalsIgnoreCase("telegram")){
            smi = new Telegram();
        }
        else {
            System.out.println("escolha um app");
        }

        smi.enviarMensagem();
        smi.receberMensagem();


}}

