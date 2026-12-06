package DesafioIphone;
import DesafioIphone.Navegador.Safari;
import DesafioIphone.RepdrodutorMusical.Sptofy;
import DesafioIphone.Telefone.Ligação;
import java.util.Scanner;

public class Iphone {


    public static void main(){
        Scanner scanner = new Scanner(System.in);
        Sptofy sptofy = new Sptofy();
        Safari safari = new Safari();
        Ligação ligaçao = new Ligação();

        int escolha = 0;
        //parte de escolhar
        System.out.println("Escolha o seu app: ");
        System.out.println("1.Spotfy");
        System.out.println("2.Safari");
        System.out.println("3.Ligação");
        escolha = scanner.nextInt();

        if (escolha == 1){//parte spotfy
            System.out.println("Abrindo Spotfy...");
            for (int conta = 0;conta <= 3; conta++){
                System.out.println("...");
            }
            sptofy.selecionarMusica();
            sptofy.tocar();
            sptofy.pausar();

        }
        else if (escolha == 2){//parte safari
            System.out.println("Abrindo Safari...");
            for (int conta = 0;conta <= 3; conta++){
                System.out.println("...");
            }
            safari.exibir();
            safari.adicionarAba();
            safari.pesquisarSite();
            safari.atualizar();
        }
        else if (escolha == 3){//parte telefone
            System.out.println("Abrindo telefone...");
            for (int conta = 0;conta <= 3; conta++){
                System.out.println("...");
            }

            ligaçao.escolherPessoa();
            ligaçao.ligar();
            ligaçao.atendeer();

    }
}
}
