package Visibilidade_dos_recursos.Exemplos.Lanchonete.atendimento.cozinha;

import Visibilidade_dos_recursos.Exemplos.Lanchonete.atendimento.Atendente;

public class Cozinheiro {

    //pode ser default
    public void  adicionarLancheNoBalcao(){
        System.out.println("ADICIONANDO LACNHE NATURAL HAMBURGUER NO BALCAO");
    }

    //pode ser default
    public void  adicionarSucoNoBalcao(){
        System.out.println("ADICIONANDO SUCO NO BALCAO");
    }

    //pode ser default
    public void  adicionarComboNoBalcao(){
        adicionarSucoNoBalcao();
        adicionarLancheNoBalcao();
    }


    private void prepararLanche(){
        System.out.println("PREPARANDO LANCHE TIPO HAMBURGUER ");
    }

    private void prepararVitamina(){
        System.out.println("PREPARANDO VITAMINA");
    }

    private void prepararCombo(){
        prepararLanche();
        prepararVitamina();
    }

    private void selecionarIngredientesLanche(){
        System.out.println("SELECIONADO O PÃO, SALADA, OVO E CARNE");
    }

    private void selecionarIngredientesVitamina(){
        System.out.println("SELECIONADO FRUTA, LEITE E SUCO");
    }

    private void lavarIngredientes(){
        System.out.println("LAVANDO INGREDIENTES");
    }

    private void baterVitaminaLiquidificador(){
        System.out.println("BATENDO VITAMINA LIQUIDIFICADOR");
    }

    private void fritarIngredientesLanche(){
        System.out.println("FRITANDO A CARNE E OVO PARA O HAMBURGUER");
    }

     void pedirParaTrocarGas(Almoxarife meuAmigo){
        meuAmigo.trocarGas();
    }

     void pedirIngredientes(Almoxarife almoxarife){
        almoxarife.entregarIngrediente();
    }

}
