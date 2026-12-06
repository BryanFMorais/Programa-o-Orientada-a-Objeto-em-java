package DesafioIphone.Telefone;


import java.util.Random;
import java.util.Scanner;

public class Ligação implements Telefone {
    Scanner scanner = new Scanner(System.in);
    String  pessoa= "";
    @Override
    public void escolherPessoa() {
        System.out.println("Digite o nome do contato que deseja ligar: ");
        pessoa = scanner.nextLine();

    }

    @Override
    public void ligar() {
        String escolha = "n";
        System.out.println("Deseja ligar para " + pessoa + "?");
        System.out.println("S/N");
        escolha = scanner.nextLine();
        escolha = escolha.toLowerCase();

        while (escolha.equalsIgnoreCase("n")){
            escolherPessoa();
        }
        System.out.println("Ligando para " + pessoa);

        if (atendeu() == true){
            correio();
        }
    }

    @Override
    public void atendeer() {
        System.out.println("numero desconhecido te ligando deseja atender?");
        System.out.println("S/N");
        String escolha = scanner.nextLine();
        escolha = escolha.toLowerCase();

        if (escolha == ("s")){
            System.out.println("Ligação atendida");
        }
        else if (escolha == ("n")) {
            System.out.println("Ligação não atendida");
        }
        else System.out.println("ligação perdida");

    }

    @Override
    public void correio() {
        System.out.println("a ligação Não pode ser atendida. deseja enviar uma mensagem?");
        System.out.println("S/N");

        String escolha = scanner.nextLine();
        escolha = escolha.toLowerCase();

        if (escolha == ("s")){
            System.out.println("digite sua mensagem: ");
            String decisao = "n";
            decisao = decisao.toLowerCase();

        while(decisao == ("n")){
                String mensagem = scanner.nextLine();
                System.out.println("Deseja enviar a seguinte mensagem?: " + mensagem);
                System.out.println("S/N");
                decisao = scanner.nextLine();
            }

        }
        else escolherPessoa();
        scanner.close();
    }

    private static boolean atendeu(){
        boolean atendeu = new Random().nextInt(3) == 1;
        System.out.println("atendeu?"+ atendeu);
        return !atendeu;
    }

}
