package Getters_e_Setters.Exemplos;

public class Aluno {

    /*
    GRAÇAS A UM BOM DEUS E AMADO PAI QUE TA LA EM CIMA PENSANDO NA GENTE. AS IDES tem a opçao de criar o os getters e
    setter de forma automatica :D basta clicar com o botão direito e generate.

    e da pra adicionar mais dps
     */



    private String nome;
    private int idade;
    private String sexo;

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
