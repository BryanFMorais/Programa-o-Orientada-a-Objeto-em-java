package Inteface.exemplo.Multifuncional;

import Inteface.exemplo.Copiadora.Copiadora;
import Inteface.exemplo.Digitalizadora.Digitalizadora;
import Inteface.exemplo.Impressora.Impressora;

public class EquipamentoMultifuncional implements Copiadora, Digitalizadora, Impressora {
    @Override
    public void copiar() {
        System.out.println("copiando via equipamento multifuncional");
    }

    @Override
    public void digitalizar() {
        System.out.println("digitalizando via equipamento multifuncional");
    }

    @Override
    public void imprimir() {
        System.out.println("Imprimindo via equipamento multifuncional");
    }
}
