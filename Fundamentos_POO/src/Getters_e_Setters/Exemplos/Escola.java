package Getters_e_Setters.Exemplos;

public class Escola {
    public static void main(String[] args){
        Aluno felipe = new Aluno();
        felipe.setNome("felipe");
        felipe.setIdade(8);
        felipe.setSexo("masculino");

        System.out.println("o aluno "+ felipe.getNome() + " tem " + felipe.getIdade()+ (" anos e e ") + felipe.getSexo());



    }




}
