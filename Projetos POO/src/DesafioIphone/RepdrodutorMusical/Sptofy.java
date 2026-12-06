package DesafioIphone.RepdrodutorMusical;

import java.util.Scanner;

public class Sptofy implements ReprodutorMusical{
    Scanner scanner = new Scanner(System.in);

    @Override
    public void selecionarMusica() {
        System.out.println("escolha sua musica");
      String  musica = scanner.nextLine();
        System.out.println("Musica selecionada: "+musica);

    }

    @Override
    public void tocar() {
       String decisao = "N";
        while (decisao.equalsIgnoreCase("N")) {
            System.out.println("Deseja tocar esta musica?");
            System.out.println("S/N");
            decisao = scanner.nextLine();
            decisao = decisao.toLowerCase();
            if (decisao == ("n")){
                selecionarMusica();
            }

        }
        System.out.println("Tocando musica");
    }




    @Override
    public void pausar() {
        System.out.println("deseja pausar a musica?");
        System.out.println("S/N");
        String escolha;

        escolha = scanner.nextLine();
        escolha = escolha.toLowerCase();
        if (escolha == ("s")){
            System.out.println("Pausando");
        } else if (escolha == ("n")){
            System.out.println("Ok");
        }
    }


}
