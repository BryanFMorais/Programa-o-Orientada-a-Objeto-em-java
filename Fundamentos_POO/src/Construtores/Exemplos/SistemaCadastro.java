package Construtores.Exemplos;

public class SistemaCadastro {

   public static void main(String[] args) {
       //criamos uma pessoa no sistema
       Pessoa marcos = new Pessoa("marcos","123");

       //definimos o endereço de marcos
       marcos.setEndereco("rua das marias");

       //e como definiur o nome e cpf de marcos?

       //imprimindo o marcos sem o nome e cpf

       System.out.println(marcos.getNome() + "-" + marcos.getCpf());

    }
}
