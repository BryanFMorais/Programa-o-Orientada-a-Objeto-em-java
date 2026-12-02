**UML**

Linguagem de Modelagem Unificada ou UML é uma notação que possibilita a representação Grafica do projeto

Na UML temo Três conceitos necessarios para compreendermos incialmente:

**Diagrams, Elementos e Relacionamentos.**


As notações UML são distribuidas em duas categorias de diagramas, a estrutural e comportamental confome listagem abaixo:

**Diagramas Estruturais**

**Diagramas de Classe:** o Diagrama de classes e utilizado para fazer a representação de estruturas de classes de negocio, interface e outros componentes do sistema. Por esta caracteristica, este diagrama e considerado o mais importante para a UML, pois auxilia a maioria dos demais diagramas

**Diagramas de Objetos:** Este Diagrama representa os objetos existentes em um determinado instante ou fato na aplicação. Assim conseguimos ter uma perspectiva do estado de nossos objetos mediante a interação dos usuarios no sistema


**Diagrama de classe**
ilustra **Graficamente** como classes serão estruturadas e interligadas entre si diante da proposta do nosso software.

Em diagrama a estrutura das classes e constituida por:

Identificação: NOme e/ou finalidade da classe
Atributos: Propriedades e/ou caracteristicas
operações: Ações e/ou metodos

**relacionamentos**

em um diagrama as classes podem existir de forma indepentede, mas obviamente haverá em alguma etapa da aplicalçao e necessidade de algumas se relacionarem, o que devemos compreender é o nivel de dependencia entre elas:

Associação

uma associação define um relcaionametno entre duas classes, permitindo que um objeto tenha acesso a estrutura de um outro objeto

classe A ---> classe B- associação simples- a para b
classe A <---> classe B- associação bidercional

classe A <>---> classe B- agregação   ] 
                                        ------- basicamente e a dependecia real de uma classe com a outra
classe A <@>----> classe B- composição]


**Agregação:** Em uma agregação a classe principal contem uma realação com outra classe mas ela pode existir sem a classe agregadora. imagina em um cadastro de candidatos, podemos encontrar candidatos que ainda não possuem uma profissão.

**Composição**: ja caracteriza uma dependencia existencial entre a classe principal e a classe associada. imaginamos que uma admissão so podera existir contendo suas informações basicas e a composição do candidato selecionado

multiplicidade nem sempre o relcaionamento entre as classes ser de **um para um**, um determinado cenario podera exigir multiplicadedes especificas conforme opcoes abaixo:

1.. representa uma associação **contendo um elemento.**
*. representa uma associação **contendo uma lista de elementos.**
0..1 representa uma associação **contendo zero ou um elemento.**
0..* represetna uma associação **contendo zero ou uma lista de elementos.**
1..* representa uma associação **contendo um ou uma lista de elementos.**

   **Visibilidade**
os atributos e metodos de uma classe podem receber niveis de visibilidade, e na UML existem simbolos que representam cada um deles.

(+) visibilidade publica
(#) visiblidade protegida (muito associada com heranca)
(-) visibilidade privada

Representação

![img_1.png](img_1.png)


