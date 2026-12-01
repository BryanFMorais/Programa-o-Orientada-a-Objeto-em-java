package Visibilidade_dos_recursos.Exemplos.Lanchonete.Area.Cliente;

public class Cliente {

    public void escolherLanche(){
        System.out.println("ESCOLHENDO O LANCHE");
    }
    public void fazerPedido(){
        System.out.println("FAZENDO O PEDIDO");
    }
    private void consultarSaldoAplicativo(){
        System.out.println("CONSULTANDO SALDO NO APLICATIVO");
    }
    public void pagarConta(){
        consultarSaldoAplicativo();
        System.out.println("PAGANDO A CONTA");
    }


}
