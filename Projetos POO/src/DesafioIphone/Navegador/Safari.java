package DesafioIphone.Navegador;

import java.util.Scanner;

public class Safari implements Navegador{
Scanner scanner = new Scanner(System.in);
    @Override
    public void exibir() {
        System.out.println("exbindo pagina principal");
    }

    @Override
    public void atualizar() {
        String escolha;
        System.out.println("deseja atualizar a pagina?");
        System.out.println("S/N");
        escolha = scanner.nextLine();
        escolha = escolha.toLowerCase();
        if (escolha == ("s")) {
            System.out.println("Atualizando pagina");

        }
    }

    @Override
    public void adicionarAba(){
        String escolha;
            System.out.println("Deseja adicionar uma aba nova?");
            System.out.println("S/N");
            escolha = scanner.nextLine();
            escolha = escolha.toLowerCase();
            if (escolha == "s"){
                System.out.println("Nova aba adicionada");

        }
    }

    @Override
    public void pesquisarSite() {
        String site;
        System.out.println("escreva o site o nome do site que deseja pesquisar:");
        site = scanner.nextLine();
        scanner.close();

        System.out.println("entrando no site: " + site);
    }
}
