package Visibilidade_dos_recursos.Exemplos.Lanchonete;

import Visibilidade_dos_recursos.Exemplos.Lanchonete.Area.Cliente.Cliente;
import Visibilidade_dos_recursos.Exemplos.Lanchonete.atendimento.Atendente;
import Visibilidade_dos_recursos.Exemplos.Lanchonete.atendimento.cozinha.Cozinheiro;

public class Estabelecimento {
    public static void main(String[] args) {
        Cozinheiro cozinheiro = new Cozinheiro();

        //ações que o estabelecimento precisa ter ciencia
        cozinheiro.adicionarLancheNoBalcao();
        cozinheiro.adicionarSucoNoBalcao();
        cozinheiro.adicionarComboNoBalcao();

        Atendente atendente = new Atendente();
        atendente.pegarPedidoBalcao();
        atendente.receberPagamento();
        atendente.servindoMesa();



        Cliente cliente = new Cliente();
        cliente.escolherLanche();
        cliente.fazerPedido();
        cliente.pagarConta();




    }
}
