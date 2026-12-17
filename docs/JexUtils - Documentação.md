# JexUtils – Documentação

## O que é JexUtils

JexUtils é basicamente um sistema de classes que formam um auxiliar para
seu programa Java, você pode importar todos os que você quiser com
import e então usá-los livremente.

A versão 1.0, a atual, possui as seguintes ferramentas:

1.  JexProperties;
2.  JexLog;
3.  JexWait;
4.  JexInput;
5.  JexUtils;
6.  JexTime;

Por ser uma versão inicial esses são ainda recursos simples e limitados,
mas já ajudam a criar aplicações simples em Java, e eles são totalmente
de open source, cada, classe, cada arquivo, tudo é open source, ou seja,
você pode alterar e melhorar o JexUtils e publicá-lo para as pessoas,
além de você poder pessoalmente alterar as classes para seu uso pessoal.

## Forma de instalação (fase inicial)

Para instalar o JexUtils, você precisa apenas baixar o arquivo .zip
disponibilizado na aba releases do GitHub, não existe um método de
simplesmente instalar, pois ele é uma pacote de utilitários, ele pode ou
não ser usado em seu projeto, você decide, talvez um dia exista um
arquivo que instala e depois aplica em projetos que você quiser, mas por
enquanto não há um meio oficial de instalá-lo na sua máquina.

## Funções de cada ferramenta

### JexLog

A JexLog possui uma ampla variedade de funções que podem ser usadas:
Como *imprimir(), imprimirML(), imprimirT(), erro()*, e outras muito
usadas.

* **imprimir****()*****: **Essa é a clássica, é equivalente a
*System.out.println(“Seu texto”); *Ele basicamente funciona assim:
Quando você digita imprimir, você pode passar qualquer valor, desde que
seja de um valor como *Integer, Character, Boolean, String, Long, Byte,
Short, Double *ou *Float*. Caso você queira imprimir um objeto, como
*Objeto meuObjeto = new Objeto();* você deverá converter, pois o
*imprimir() *só aceita os citados anteriormente.

* **i****mprimirML****()*****: **Este é praticamente idêntico ao
*imprimir() *porém ele imprime na mesma linha, só desce se colocar o
comando de quebra de linha no final ou na frente, mas diferente do
anterior que imprimia na mesma linha e descia, esse já não desce.

* **erro****()*****: **Este agora já imprime em vermelho a mensagem que
você quiser, um texto vermelho e imprimido com está função, com a cor
vermelha indicando erro, deixando claro que algo está errado.

* **erroML****()*****: **Agora o comando *erroML()* imprime a mensagem de
erro igual ao *erro()* padrão, porém ele imprime na mesma linha.

* **ImprimirT****()***: A função *imprimirT()* recebe dois parâmetros, o
texto, e o estilo do título, entre 1 e 2, então, conforme escolhido ele
imprime o título, mas, caso nenhum seja escolhido, ele não irá mostrar o
título.

* **sucesso()***: Este imprime em verde a mensagem que você quiser,
indicando que deu certo.

* **sucessoML()***: Agora este faz o mesmo que *sucesso()*, mas na mesma
linha.

* **aviso()***: Mostra na tela em amarelo o texto que você escolheu, útil
para indicar um ponto de atenção.

* **avisoML()***: Também mostra na tela em amarelo o texto de aviso mas
na mesma linha.

* **destaque()***: Marca o texto passando negrito, deixando o destacado.

* **destaqueML()***: Marca o texto passando com negrito só que na mesma
linha.

* **personalizado()***: Este é o mais livre, permite que você coloque
fundo colorido, texto colorido, sublinhado, negrito, e outras coisas
incríveis, apenas passando uma *List\<String\>* para ele e o seu texto.

* **personalizadoML()***: Igual o *personalizado()*, ele mostra o texto
personalizado na mesma linha.

* **mudarCor()***: Permite mudar a cor de tudo até que seja redefinido
com *resetarCor()*, bom para destacar grandes blocos de textos ou
documentações pequenas.

* **resetarCor()***: Redefine a cor e todos os estilos aplicados e
acumulados ao longo do programa.

### JexWait

* **congelar(): ***Está é a única função do JexWait, ele apenas espera um
certo tempo em milissegundos, o programa congela junto.

### JexTime

* definirFormatoData(): *Define o formato da data.

* definirFormatoHora():* Define o formato da hora.

* definirFormatoDataHora():* Define o formato da data e hora.

* getHorarioAtual():* Devolve o horário atual.

* getDataAtual():* Devolve a data atual.

* getDataHoraAtual():* Devolve a hora e a data atual.

* getAno():* Devolve o ano atual.

* getMes():* Devolve o mês atual.

* getDia():* Devolve o dia atual.

* getDiaDaSemana():* Devolve o dia da semana atual.

* getDataHoraDeLocal():* Devolve data e hora do local passado.

### JexProperties

* definirPropriedade():* Este define o valor de uma propriedade.

* obterPropriedade():* Este devolve o valor de uma propriedade.

* carregarPropriedades():* Este carrega as propriedades.

* salvarPropriedades():* Este salva as propriedades.

### JexInput

* lerEntrada():* Lê a entrada, apenas lê, não imprime nada.

* lerEntradaM():* Imprime o que for pedido e então lê a entrada.
