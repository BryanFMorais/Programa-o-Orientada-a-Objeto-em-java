package DesafioBanco.Conta;

import DesafioBanco.Cliente.Cliente;

public class ContaPoupança  extends Conta {

    public ContaPoupança(Cliente cliente) {
        super(cliente);
    }

    @Override
    public void ImprimirExtrato() {
        System.out.println("==== Extrato Conta Poupança ====");
        imprimirInfosComuns();
    }
}
