package DesafioBanco;

import DesafioBanco.Cliente.Cliente;
import DesafioBanco.Conta.Conta;
import DesafioBanco.Conta.ContaCorrente;
import DesafioBanco.Conta.ContaPoupança;

public class main {
    public static void main(String[] args){

        Cliente brau = new Cliente();
        brau.setNome("Brau");

        Conta cc = new ContaCorrente(brau);
        Conta poupanca = new ContaPoupança(brau);


        cc.depositar(100);
        cc.transferir(50,poupanca);

        cc.ImprimirExtrato();
        poupanca.ImprimirExtrato();
    }
}
