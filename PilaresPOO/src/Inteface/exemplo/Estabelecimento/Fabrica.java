package Inteface.exemplo.Estabelecimento;

import Inteface.exemplo.Copiadora.Copiadora;
import Inteface.exemplo.Digitalizadora.Digitalizadora;
import Inteface.exemplo.Impressora.DeskJet;
import Inteface.exemplo.Impressora.Impressora;
import Inteface.exemplo.Impressora.LaserJet;
import Inteface.exemplo.Multifuncional.EquipamentoMultifuncional;

public class Fabrica {
   public static void main(String[] args) {

       EquipamentoMultifuncional em = new EquipamentoMultifuncional();
       DeskJet deskJet = new DeskJet();

       Impressora impressora = em;
       Digitalizadora digitalizadora = em;
       Copiadora copiadora = em;
       impressora.imprimir();

    }
}
