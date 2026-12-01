package Classes;

import java.awt.*;


// não esta estruturada em java beans
public class ClassesEscola {
   public static void main(String[] args) throws Exception{

       ClassesEstudante estudante1 = new ClassesEstudante();
       estudante1.nome = "Bryan";
       estudante1.idade = 20;
       estudante1.sexo= "masculino";
       estudante1.cor = Color.white;


       ClassesEstudante estudante2 = new ClassesEstudante();
       estudante2.nome = "Nicolas";
       estudante2.idade = 24;
       estudante2.sexo= "masculino";
       estudante2.cor = Color.white;

       System.out.printf(estudante2.nome, estudante2.sexo, estudante2.idade, estudante2.cor);
       System.out.println(estudante1);
    }



}
