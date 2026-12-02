seguindo a convensão de Java Beans

os metodos **getter** e **setter** são utilizados para buscar valores de atributos ou definir novos valores de atributos
de instâncias de classes

o método **getter** retorna o valor do atributo especificado

o método **setter** define outro novo valor para atributo especificado

Vemos o código no package de exemplos na criação de um objeto Aluno com nome e idade

//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--//--

seguindo a convensão Java beans, uma classe que contem esta estrutura de estados deverá seguir as regras abaixo:

Os atributos precisam ter o modificador de acesso **private.  Ex.:private String nome;**

como agora os atributos estarão somente a nível de classe, precisaremos dos métodos **getX e setX, Ex.: getNome() e 
setNome(String novoNome)**

o metodo **get** é responsavel por obter o valor atual do atributo, logo ele precisa ser public e retornar um tipo correspondente ao valor, **EX.: public String getNOme(){}**

o metodo **set** e responsavel por definir ou modificar o valor de um atributo em um objeto, logo ele tambem precisa ser public, receber um parametro do mesmo tipo da variavel mas não retorna nenhum valor void.

Ex: public void setNome(String newNome)