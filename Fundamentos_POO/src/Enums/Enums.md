**Enums**

Enum é um tipo especial de classe onde os objetos são previamente criados,
imutaveis e disponiveis por toda aplicação

Usamos enum quando o nosso modelo de negocio contem objetos de mesmo contexto que já existem de pré-estabelecida com a certeza de não haver tanta alteração de valores

**Exemplos:**

Grau de Escolaridade: Analfabeto, Fundamental, Médio, Superior
Estado Civil: Solteiro, Casado, Divorciado, Viúvo
Estados Brasileiros: São Paulo, Rio de Janeiro, Piauí, Maranhão

**OBS: Não confunda uma lista de constantes com Enum**

enquanto que uma constante é uma variavel de tipo valor imutavel,
um enum é um conjunto de objetos já pré-definidos na aplicação.

como um enum é um conjunto de objetos, logo, estes objetos podemos conter atributos e metodos. veja o exemplo de um Enum para disponibilizar os quatro estados brasileiros citados acima, contendo informações de: nome, sigla e um metodo que pega o nome de cada estado e ja retorna para tudo maiusculo



