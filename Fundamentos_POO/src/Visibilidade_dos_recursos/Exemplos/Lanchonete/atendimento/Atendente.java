package Visibilidade_dos_recursos.Exemplos.Lanchonete.atendimento;

public class Atendente {

    private void pegarLancheCozinha(){
        System.out.println("PEGANDO O LANCHE NA COZINHA");
    }

    public void receberPagamento(){
        System.out.println("RECEBENDO PAGAMENTO");
    }

    public void pegarPedidoBalcao(){
        System.out.println("PEGANDO O PEDIDO NO BALCÃO");
    }
    public void servindoMesa(){
        pegarLancheCozinha();
        System.out.println("SERVINDO MESA");
    }
}
