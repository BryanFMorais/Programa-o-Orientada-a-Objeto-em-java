**POLIMORFISMO**

**--Um mesmo comportamento de varias maneiras--**

mesmo método ou tipo pode se comportar de maneiras diferentes dependendo do objeto real que está executando naquele momento. Na prática, você escreve um código que conversa com um tipo mais genérico — como uma superclasse (Animal) ou uma interface (Pagamento) — e cada classe concreta (Cachorro, Gato, Pix, Cartao) responde à mesma chamada do seu próprio jeito, permitindo trocar ou adicionar novos comportamentos sem reescrever quem chama o método.

**modificador protected**

permite que um atributo, método ou construtor seja acessado pela própria classe, por qualquer outra classe do mesmo pacote e também por subclasses (classes filhas), mesmo que estejam em pacotes diferentes. Na prática, ele funciona como um meio-termo entre deixar tudo aberto (public) e esconder por completo (private), sendo muito útil quando você quer compartilhar certos detalhes internos com classes filhas que estendem o comportamento da classe pai, sem expor esses detalhes para o resto do sistema solto.
