package a01_logica_de_programacao;
/**
 * A07 - Tipos de Dados
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A07
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Variáveis, Constantes
 * @proximos       Operadores Aritméticos
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A07_TiposDeDados {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * Um tipo de dado define qual tipo de informação uma variável
     * pode guardar.
     *
     * Na aula de Variáveis, vimos que toda variável possui:
     *
     * - um nome;
     * - um tipo;
     * - um valor.
     *
     * Nesta aula, o foco é o TIPO.
     *
     * Exemplo:
     *
     * int idade = 28;
     * double saldo = 150.75;
     * boolean ativo = true;
     * char categoria = 'A';
     * String nome = "Ana";
     *
     * Cada variável acima guarda um tipo diferente de informação:
     *
     * idade     → número inteiro
     * saldo     → número decimal
     * ativo     → verdadeiro ou falso
     * categoria → um único caractere
     * nome      → um texto
     *
     * O tipo informa ao Java:
     *
     * - quais valores a variável aceita;
     * - quanto espaço de memória ela ocupa;
     * - quais operações podem ser feitas com ela.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * Em Java, o tipo é escrito ANTES do nome da variável:
     *
     * tipo nomeDaVariavel = valor;
     *
     * Exemplo:
     *
     * int quantidade = 10;
     *
     * Nesse caso:
     *
     *     int        → tipo
     *     quantidade → nome
     *     10         → valor
     *
     *
     * Depois de declarada, a variável mantém o mesmo tipo até o
     * fim da sua existência.
     *
     * O valor pode mudar:
     *
     * quantidade = 25;
     *
     * Mas o tipo não:
     *
     * quantidade = "vinte e cinco";
     *
     * Essa linha gera ERRO DE COMPILAÇÃO, porque "vinte e cinco" é
     * um texto e a variável quantidade foi declarada como int.
     *
     *
     * O compilador verifica os tipos ANTES de o programa executar.
     *
     * Por isso dizemos que Java é uma linguagem de tipagem estática:
     * os tipos são conhecidos e conferidos durante a compilação.
     */


    /*
     * OS DOIS GRUPOS DE TIPOS
     * -------------------------------------------------------------
     * Em Java, os tipos de dados se dividem em dois grandes grupos:
     *
     *
     * 1. TIPOS PRIMITIVOS
     *
     * São os tipos mais básicos da linguagem.
     *
     * Guardam diretamente o valor.
     *
     * Existem exatamente 8:
     *
     * byte, short, int, long, float, double, char e boolean
     *
     * Todos são escritos com letra minúscula.
     *
     *
     * 2. TIPOS POR REFERÊNCIA
     *
     * Não guardam o valor diretamente.
     *
     * Guardam uma REFERÊNCIA, ou seja, a indicação de onde o objeto
     * está localizado na memória.
     *
     * O exemplo mais comum é:
     *
     * String
     *
     * Observe que String começa com letra MAIÚSCULA.
     *
     * Tipos por referência normalmente são classes, e classes em
     * Java começam com letra maiúscula.
     *
     *
     * Visualmente:
     *
     *     PRIMITIVO                     REFERÊNCIA
     *
     *     int idade = 28;               String nome = "Ana";
     *
     *     idade                         nome
     *     ┌──────┐                      ┌──────────┐     ┌───────┐
     *     │  28  │                      │ endereço │ ──→ │ "Ana" │
     *     └──────┘                      └──────────┘     └───────┘
     *
     * A variável primitiva contém o próprio valor.
     *
     * A variável por referência aponta para onde o valor está.
     *
     * Os detalhes dos tipos por referência serão aprofundados no
     * Módulo 2 (Tipos Primitivos e Tipos Referência) e no Módulo 3
     * (Programação Orientada a Objetos).
     */


    /*
     * OS 8 TIPOS PRIMITIVOS
     * -------------------------------------------------------------
     *
     * TIPO     TAMANHO  O QUE GUARDA             EXEMPLO
     *
     * byte     8 bits   inteiro pequeno          byte nivel = 3;
     * short    16 bits  inteiro médio            short ano = 2026;
     * int      32 bits  inteiro (padrão)         int idade = 28;
     * long     64 bits  inteiro muito grande     long distancia = 150_000_000L;
     * float    32 bits  decimal (menos preciso)  float peso = 72.5f;
     * double   64 bits  decimal (padrão)         double saldo = 150.75;
     * char     16 bits  um único caractere       char categoria = 'A';
     * boolean  -        true ou false            boolean ativo = true;
     *
     *
     * Para facilitar, podemos separar em quatro famílias:
     *
     * INTEIROS   → byte, short, int, long
     * DECIMAIS   → float, double
     * CARACTERE  → char
     * LÓGICO     → boolean
     */


    /*
     * TIPOS INTEIROS
     * -------------------------------------------------------------
     * Guardam números SEM casas decimais.
     *
     * A diferença entre eles é o tamanho, ou seja, a faixa de
     * valores que cada um consegue representar:
     *
     * byte   → de -128 até 127
     *
     * short  → de -32.768 até 32.767
     *
     * int    → de -2.147.483.648 até 2.147.483.647
     *          (aproximadamente 2,1 bilhões)
     *
     * long   → de -9.223.372.036.854.775.808
     *          até 9.223.372.036.854.775.807
     *          (aproximadamente 9,2 quintilhões)
     *
     *
     * Na prática, o int é o tipo inteiro mais utilizado.
     *
     * Ele atende a maioria das situações do dia a dia: idade,
     * quantidade de produtos, número de parcelas, pontuação, etc.
     *
     * O long é utilizado quando o valor pode passar de 2,1 bilhões,
     * como a população mundial, identificadores de sistemas grandes
     * ou medidas de tempo em milissegundos.
     *
     * O byte e o short aparecem em situações mais específicas, como
     * manipulação de arquivos e economia de memória em grandes
     * volumes de dados.
     */


    /*
     * O SUFIXO L DO LONG
     * -------------------------------------------------------------
     * Quando escrevemos um número inteiro diretamente no código, o
     * Java considera, por padrão, que ele é um int.
     *
     * Por isso:
     *
     * long populacao = 8100000000;
     *
     * gera ERRO DE COMPILAÇÃO.
     *
     * O número 8100000000 passa do limite do int, e o Java ainda
     * está tratando esse número como int.
     *
     * Para informar que o valor é um long, utilizamos o sufixo L:
     *
     * long populacao = 8100000000L;
     *
     * Também é possível usar l minúsculo, mas não é recomendado,
     * porque l pode ser confundido com o número 1.
     */


    /*
     * TIPOS DECIMAIS
     * -------------------------------------------------------------
     * Guardam números COM casas decimais, chamados de números de
     * ponto flutuante.
     *
     * float  → 32 bits, aproximadamente 6 a 7 dígitos de precisão
     *
     * double → 64 bits, aproximadamente 15 a 16 dígitos de precisão
     *
     *
     * O double é o tipo decimal padrão do Java.
     *
     * Quando escrevemos:
     *
     * 150.75
     *
     * o Java entende esse valor como double.
     *
     * Por isso, para usar float, precisamos do sufixo f:
     *
     * float peso = 72.5f;
     *
     * Sem o f:
     *
     * float peso = 72.5;
     *
     * gera ERRO DE COMPILAÇÃO, porque o Java não coloca
     * automaticamente um double (maior) dentro de um float (menor).
     *
     *
     * IMPORTANTE:
     *
     * Em Java, as casas decimais são separadas por PONTO, e não por
     * vírgula.
     *
     * Correto:   150.75
     * Incorreto: 150,75
     */


    /*
     * CHAR
     * -------------------------------------------------------------
     * O char guarda UM ÚNICO caractere: uma letra, um número, um
     * símbolo ou um espaço.
     *
     * Ele é escrito entre ASPAS SIMPLES:
     *
     * char categoria = 'A';
     * char digito = '7';
     * char simbolo = '@';
     *
     *
     * Atenção:
     *
     * '7' (char) é diferente de 7 (int).
     *
     * '7' representa o símbolo do número sete, como uma tecla do
     * teclado.
     *
     * 7 representa a quantidade sete, que pode ser usada em
     * cálculos.
     *
     *
     * Internamente, todo char é armazenado como um número que
     * identifica o caractere em uma tabela chamada Unicode.
     *
     * Por exemplo, o caractere 'A' corresponde ao número 65.
     */


    /*
     * BOOLEAN
     * -------------------------------------------------------------
     * O boolean guarda apenas dois valores possíveis:
     *
     * true  → verdadeiro
     * false → falso
     *
     * Exemplo:
     *
     * boolean clienteAtivo = true;
     * boolean pagamentoAprovado = false;
     *
     * Ele é muito utilizado para representar respostas de "sim" ou
     * "não", e será a base das próximas aulas de operadores
     * relacionais, operadores lógicos e estruturas condicionais.
     *
     * true e false são escritos SEM aspas.
     *
     * "true" entre aspas é um texto (String), e não um boolean.
     */


    /*
     * STRING: UM TIPO POR REFERÊNCIA
     * -------------------------------------------------------------
     * Para guardar textos, utilizamos String.
     *
     * O texto é escrito entre ASPAS DUPLAS:
     *
     * String nome = "Ana";
     * String cidade = "Brasília";
     * String mensagem = "Pagamento aprovado";
     *
     * Uma String pode ter qualquer quantidade de caracteres,
     * inclusive nenhum:
     *
     * String vazia = "";
     *
     *
     * Resumindo a diferença entre aspas:
     *
     * 'A'  → aspas simples → char   → exatamente um caractere
     *
     * "A"  → aspas duplas  → String → um texto (com um ou mais
     *                                 caracteres, ou nenhum)
     *
     *
     * Apesar de não ser primitiva, a String é usada desde as
     * primeiras linhas de qualquer programa Java, por isso ela já
     * aparece aqui.
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * O computador armazena tudo como sequências de 0 e 1.
     *
     * A mesma sequência de bits pode representar coisas diferentes
     * dependendo de como é interpretada: um número, uma letra ou um
     * valor verdadeiro/falso.
     *
     * O tipo de dado é o que diz ao Java COMO interpretar aquele
     * espaço de memória.
     *
     * Além disso, os tipos existem para:
     *
     * - reservar a quantidade certa de memória para cada valor;
     *
     * - impedir operações sem sentido, como multiplicar um texto
     *   por um valor verdadeiro/falso;
     *
     * - encontrar erros ANTES de o programa executar, durante a
     *   compilação;
     *
     * - deixar claro, para quem lê o código, que tipo de informação
     *   cada variável representa.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Sempre.
     *
     * Em Java, toda variável precisa de um tipo.
     *
     * A pergunta correta não é SE vamos usar um tipo, mas QUAL tipo
     * representa melhor a informação.
     *
     * Um guia prático para o dia a dia:
     *
     * Quantidades, idades, contagens       → int
     *
     * Valores que podem passar de 2 bi     → long
     *
     * Medidas, médias, porcentagens        → double
     *
     * Respostas de sim ou não              → boolean
     *
     * Um único símbolo, letra ou código    → char
     *
     * Nomes, mensagens, endereços          → String
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     * Evite escolher um tipo apenas porque ele "funciona".
     *
     * Alguns exemplos de escolhas inadequadas:
     *
     * - usar double para quantidades que nunca terão casas
     *   decimais, como número de alunos;
     *
     * - usar String para guardar números que serão usados em
     *   cálculos, como "150.75";
     *
     * - usar byte ou short apenas para "economizar memória" em
     *   variáveis comuns, correndo o risco de estourar o limite;
     *
     * - usar float sem necessidade, quando double é o padrão da
     *   linguagem e oferece mais precisão.
     *
     * Também é importante saber que double e float NÃO são
     * adequados para cálculos financeiros que exigem precisão
     * exata. Para esses casos, o Java oferece a classe BigDecimal,
     * criada para representar valores decimais com exatidão.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Permitem que o compilador encontre erros antes da execução.
     * - Deixam claro o significado de cada variável.
     * - Reservam a quantidade adequada de memória.
     * - Impedem operações incompatíveis entre valores.
     * - Facilitam a leitura e a manutenção do código.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - Exigem escolher o tipo antes de usar a variável.
     * - Cada tipo possui limites que precisam ser conhecidos.
     * - Um tipo mal escolhido pode causar estouro ou perda de
     *   precisão sem que o compilador avise.
     * - Conversões entre tipos exigem atenção.
     */


    /*
     * CONVERSÃO ENTRE TIPOS
     * -------------------------------------------------------------
     * Às vezes precisamos colocar o valor de um tipo dentro de
     * outro.
     *
     *
     * 1. DO MENOR PARA O MAIOR → AUTOMÁTICO
     *
     * int quantidade = 10;
     * double quantidadeDecimal = quantidade;
     *
     * O Java faz essa conversão sozinho, porque um double consegue
     * representar qualquer valor de um int.
     *
     * Resultado: 10.0
     *
     *
     * 2. DO MAIOR PARA O MENOR → PRECISA SER EXPLÍCITO
     *
     * double preco = 9.99;
     * int precoInteiro = preco;
     *
     * Essa linha gera ERRO DE COMPILAÇÃO.
     *
     * O Java não faz essa conversão sozinho, porque parte da
     * informação pode ser perdida.
     *
     * Para forçar a conversão, utilizamos o casting:
     *
     * int precoInteiro = (int) preco;
     *
     * Resultado: 9
     *
     * Observe que o valor NÃO é arredondado. A parte decimal é
     * simplesmente descartada.
     *
     *
     * O casting é como dizer ao Java:
     *
     * "Eu sei que posso perder informação, faça a conversão mesmo
     * assim."
     *
     * Ele será usado na próxima aula (Operadores Aritméticos) e
     * será aprofundado no Módulo 2, em Conversão de Tipos
     * (Casting).
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. USE int E double COMO PADRÃO
     *
     * São os tipos padrão da linguagem para números inteiros e
     * decimais.
     *
     * Troque por outro tipo apenas quando houver um motivo claro.
     *
     *
     * 2. PENSE NO MAIOR VALOR POSSÍVEL
     *
     * Antes de escolher um tipo inteiro, pergunte:
     *
     * "Qual é o maior valor que essa variável pode chegar a ter?"
     *
     * Se puder passar de 2,1 bilhões, use long.
     *
     *
     * 3. USE L MAIÚSCULO EM VALORES long
     *
     * Prefira:
     *
     * long distancia = 150000000L;
     *
     * em vez de:
     *
     * long distancia = 150000000l;
     *
     *
     * 4. USE UNDERSCORE EM NÚMEROS GRANDES
     *
     * Java permite separar dígitos com _ para facilitar a leitura:
     *
     * long populacao = 8_100_000_000L;
     *
     * O _ é ignorado pelo compilador e serve apenas para quem lê o
     * código.
     *
     *
     * 5. ESCOLHA O TIPO PELO SIGNIFICADO DO DADO
     *
     * Um CEP, um telefone ou um CPF são formados por dígitos, mas
     * não são usados em cálculos e podem começar com zero.
     *
     * Por isso, normalmente são representados como String.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. ATRIBUIR UM VALOR DE TIPO INCOMPATÍVEL
     *
     * Exemplo:
     *
     * int idade = "28";
     *
     * "28" está entre aspas duplas, portanto é uma String.
     *
     * O compilador apresenta um erro semelhante a:
     *
     * incompatible types: String cannot be converted to int
     *
     * O código não compila.
     *
     * Correto:
     *
     * int idade = 28;
     */


    /*
     * 2. ESQUECER OS SUFIXOS L E f
     * -------------------------------------------------------------
     * Exemplos:
     *
     * long populacao = 8100000000;
     *
     * → erro: o número é tratado como int e passa do limite.
     *
     * float peso = 72.5;
     *
     * → erro: 72.5 é double e não cabe automaticamente em float.
     *
     *
     * Correto:
     *
     * long populacao = 8100000000L;
     *
     * float peso = 72.5f;
     */


    /*
     * 3. CONFUNDIR ASPAS SIMPLES COM ASPAS DUPLAS
     * -------------------------------------------------------------
     * Exemplos:
     *
     * char categoria = "A";
     *
     * → erro: "A" é String, e não char.
     *
     * String nome = 'Ana';
     *
     * → erro: aspas simples aceitam apenas um caractere.
     *
     *
     * Correto:
     *
     * char categoria = 'A';
     *
     * String nome = "Ana";
     */


    /*
     * 4. ESTOURAR O LIMITE DO TIPO (OVERFLOW)
     * -------------------------------------------------------------
     * Este erro é mais perigoso, porque o código COMPILA.
     *
     * Exemplo:
     *
     * int valor = 2147483647;
     * valor = valor + 1;
     *
     * Poderíamos esperar:
     *
     * 2147483648
     *
     * Porém, esse número não cabe em um int.
     *
     * O valor "dá a volta" e passa a ser:
     *
     * -2147483648
     *
     * O Java não gera erro e o programa continua executando com um
     * valor completamente errado.
     *
     * O problema é de ESCOLHA DE TIPO.
     *
     * Se o valor puder crescer tanto, o tipo correto é long.
     */


    /*
     * 5. ESPERAR PRECISÃO EXATA DE DOUBLE E FLOAT
     * -------------------------------------------------------------
     * Exemplo:
     *
     * double resultado = 0.1 + 0.2;
     *
     * Poderíamos esperar:
     *
     * 0.3
     *
     * O resultado exibido é:
     *
     * 0.30000000000000004
     *
     * Isso acontece porque alguns números decimais não podem ser
     * representados com exatidão em binário, assim como 1/3 não pode
     * ser escrito com exatidão em decimal (0,3333...).
     *
     * Para a maioria dos cálculos, essa diferença é irrelevante.
     *
     * Em valores financeiros, porém, centavos fazem diferença.
     */


    /*
     * 6. ARMAZENAR UMA DIVISÃO ENTRE INTEIROS EM UM double
     * -------------------------------------------------------------
     * Exemplo:
     *
     * double media = 5 / 2;
     *
     * Poderíamos esperar:
     *
     * 2.5
     *
     * O resultado é:
     *
     * 2.0
     *
     * Por quê?
     *
     * 5 e 2 são int.
     *
     * Primeiro o Java resolve a divisão entre inteiros:
     *
     * 5 / 2 = 2
     *
     * Só DEPOIS o resultado 2 é colocado no double, virando 2.0.
     *
     * O tipo da variável que recebe o resultado não muda o tipo dos
     * valores usados no cálculo.
     *
     * Esse comportamento será aprofundado na próxima aula, de
     * Operadores Aritméticos.
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine os recipientes de uma cozinha.
     *
     * Para guardar uma pitada de sal, usamos um saleiro.
     *
     * Para guardar café, usamos uma xícara.
     *
     * Para guardar água para a semana, usamos um galão.
     *
     * Para guardar ovos, usamos uma caixa com divisórias.
     *
     *
     * Cada recipiente foi feito para um tipo de conteúdo e possui
     * uma capacidade.
     *
     * Colocar o galão inteiro de água na xícara faz a água
     * transbordar.
     *
     * Tentar guardar ovos no saleiro simplesmente não faz sentido.
     *
     *
     * Os tipos de dados funcionam da mesma forma:
     *
     * - cada tipo foi feito para um tipo de informação
     *   (inteiro, decimal, caractere, verdadeiro/falso, texto);
     *
     * - cada tipo possui uma capacidade máxima;
     *
     * - colocar um valor grande demais em um tipo pequeno faz o
     *   valor "transbordar" (overflow);
     *
     * - colocar uma informação de outra natureza gera erro de
     *   compilação.
     *
     *
     * Escolher o tipo de dado é escolher o recipiente certo para
     * aquilo que precisa ser guardado.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - CADASTRO DE CLIENTE
        // -------------------------------------------------

        String nomeCliente = "Ana Souza";
        int idadeCliente = 28;
        double saldoCliente = 1520.75;
        char planoCliente = 'P';
        boolean clienteAtivo = true;

        System.out.println("Nome: " + nomeCliente);
        System.out.println("Idade: " + idadeCliente);
        System.out.println("Saldo: R$ " + saldoCliente);
        System.out.println("Plano: " + planoCliente);
        System.out.println("Ativo: " + clienteAtivo);

        /*
         * Cada informação do cliente foi guardada no tipo que melhor
         * representa o seu significado:
         *
         * nome  → texto                  → String
         * idade → número inteiro         → int
         * saldo → número decimal         → double
         * plano → um código de uma letra → char
         * ativo → sim ou não             → boolean
         */


        // -------------------------------------------------
        // EXEMPLO 2 - TIPOS INTEIROS
        // -------------------------------------------------

        byte nivelDificuldade = 3;
        short anoFabricacao = 2026;
        int quantidadeEstoque = 1250;
        long populacaoMundial = 8_100_000_000L;

        System.out.println("Nível de dificuldade: " + nivelDificuldade);
        System.out.println("Ano de fabricação: " + anoFabricacao);
        System.out.println("Quantidade em estoque: " + quantidadeEstoque);
        System.out.println("População mundial: " + populacaoMundial);

        /*
         * Observe:
         *
         * - o sufixo L indica que o valor é long;
         *
         * - os underscores (_) em 8_100_000_000L facilitam a leitura,
         *   mas não aparecem na saída:
         *
         *   8100000000
         */


        // -------------------------------------------------
        // EXEMPLO 3 - TIPOS DECIMAIS
        // -------------------------------------------------

        float pesoProduto = 72.5f;
        double precoProduto = 149.90;

        System.out.println("Peso do produto: " + pesoProduto + " kg");
        System.out.println("Preço do produto: R$ " + precoProduto);

        /*
         * O float precisa do sufixo f.
         *
         * O double não precisa de sufixo, porque é o tipo decimal
         * padrão do Java.
         *
         * Observe também que 149.90 é exibido como 149.9.
         *
         * O zero final não muda o valor do número, por isso o Java
         * não o mostra. A formatação com duas casas decimais será
         * vista em Saída de Dados.
         */


        // -------------------------------------------------
        // EXEMPLO 4 - PRECISÃO: float x double
        // -------------------------------------------------

        float divisaoFloat = 1.0f / 3;
        double divisaoDouble = 1.0 / 3;

        System.out.println("1 / 3 com float: " + divisaoFloat);
        System.out.println("1 / 3 com double: " + divisaoDouble);

        /*
         * Saída:
         *
         * 1 / 3 com float: 0.33333334
         * 1 / 3 com double: 0.3333333333333333
         *
         * O double consegue representar mais dígitos, por isso é
         * mais preciso.
         */


        // -------------------------------------------------
        // EXEMPLO 5 - CHAR
        // -------------------------------------------------

        char letraInicial = 'A';
        char digitoVerificador = '7';

        System.out.println("Letra inicial: " + letraInicial);
        System.out.println("Dígito verificador: " + digitoVerificador);
        System.out.println("Código Unicode de 'A': " + (int) letraInicial);

        /*
         * O casting (int) mostra o número que o Java utiliza
         * internamente para representar o caractere 'A':
         *
         * 65
         */


        // -------------------------------------------------
        // EXEMPLO 6 - BOOLEAN
        // -------------------------------------------------

        boolean pagamentoAprovado = true;
        boolean pedidoEnviado = false;

        System.out.println("Pagamento aprovado: " + pagamentoAprovado);
        System.out.println("Pedido enviado: " + pedidoEnviado);


        // -------------------------------------------------
        // EXEMPLO 7 - STRING
        // -------------------------------------------------

        String cidadeEntrega = "Brasília";
        String cepEntrega = "70040-010";

        System.out.println("Cidade de entrega: " + cidadeEntrega);
        System.out.println("CEP de entrega: " + cepEntrega);

        /*
         * O CEP foi guardado como String, e não como número:
         *
         * - não será usado em cálculos;
         * - possui hífen;
         * - pode começar com zero, como em "01310-100".
         *
         * Se fosse um int, o zero inicial seria perdido.
         */


        // -------------------------------------------------
        // EXEMPLO 8 - LIMITES DOS TIPOS INTEIROS
        // -------------------------------------------------

        System.out.println("Maior byte: " + Byte.MAX_VALUE);
        System.out.println("Maior short: " + Short.MAX_VALUE);
        System.out.println("Maior int: " + Integer.MAX_VALUE);
        System.out.println("Maior long: " + Long.MAX_VALUE);

        /*
         * Byte, Short, Integer e Long são classes do Java ligadas
         * aos tipos primitivos. Elas serão estudadas no Módulo 2,
         * em Wrapper Classes.
         *
         * Por enquanto, basta saber que MAX_VALUE informa o maior
         * valor que cada tipo consegue guardar.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - CONVERSÃO AUTOMÁTICA
        // -------------------------------------------------

        int quantidadeItens = 10;
        double quantidadeItensDecimal = quantidadeItens;

        System.out.println(
                "int convertido para double: " + quantidadeItensDecimal
        );

        /*
         * O int foi colocado em um double sem nenhum casting.
         *
         * O double é "maior" que o int, então não existe risco de
         * perder informação.
         *
         * Resultado:
         *
         * 10.0
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - CONVERSÃO EXPLÍCITA (CASTING)
        // -------------------------------------------------

        double precoComCentavos = 9.99;
        int precoSemCentavos = (int) precoComCentavos;

        System.out.println("double convertido para int: " + precoSemCentavos);

        /*
         * Resultado:
         *
         * 9
         *
         * A parte decimal foi DESCARTADA, e não arredondada.
         *
         * Por isso o Java exige o casting: ele obriga o programador
         * a deixar claro que aceita essa perda.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - OVERFLOW
        // -------------------------------------------------

        int visualizacoes = 2147483647;
        visualizacoes = visualizacoes + 1;

        System.out.println(
                "Visualizações (int com overflow): " + visualizacoes
        );

        /*
         * O resultado será:
         *
         * -2147483648
         *
         * Por quê?
         *
         * 2147483647 é o maior valor possível para um int.
         *
         * Ao somar 1, o valor ultrapassa o limite e "dá a volta"
         * para o menor valor possível.
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador.
         *
         * Nenhum erro é exibido.
         *
         * O erro está na escolha do tipo para representar um valor
         * que pode crescer tanto.
         */


        // ✔ FORMA ADEQUADA PARA O CASO ANTERIOR

        long visualizacoesTotais = 2147483647L;
        visualizacoesTotais = visualizacoesTotais + 1;

        System.out.println("Visualizações (long): " + visualizacoesTotais);

        /*
         * Com long, o valor cabe com folga:
         *
         * 2147483648
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - DIVISÃO ENTRE INTEIROS
        // -------------------------------------------------

        double mediaIncorreta = 5 / 2;

        System.out.println("Média (divisão entre inteiros): " + mediaIncorreta);

        /*
         * O resultado será:
         *
         * 2.0
         *
         * e não 2.5.
         *
         * A divisão 5 / 2 acontece entre dois int, resultando em 2.
         *
         * Só depois o valor 2 é guardado no double, virando 2.0.
         */


        // ✔ FORMA ADEQUADA PARA O CASO ANTERIOR

        double mediaCorreta = 5.0 / 2;

        System.out.println("Média (divisão com double): " + mediaCorreta);

        /*
         * Como 5.0 é double, a divisão é feita com casas decimais:
         *
         * 2.5
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - PRECISÃO DE PONTO FLUTUANTE
        // -------------------------------------------------

        double valorSomado = 0.1 + 0.2;

        System.out.println("0.1 + 0.2 = " + valorSomado);

        /*
         * O resultado será:
         *
         * 0.30000000000000004
         *
         * O código compila e executa, mas o valor não é exatamente
         * 0.3.
         *
         * Para a maioria dos cálculos, essa diferença não importa.
         *
         * Em sistemas financeiros, onde cada centavo precisa estar
         * correto, utiliza-se a classe BigDecimal, criada para
         * cálculos com precisão exata.
         */


        // -------------------------------------------------
        // ❌ EXEMPLOS QUE NÃO COMPILAM
        // -------------------------------------------------

        // int idadeTexto = "28";
        // → String não pode ser convertida para int.

        // long distanciaSol = 150000000000;
        // → sem L, o número é tratado como int e passa do limite.

        // float altura = 1.75;
        // → 1.75 é double; para float, use 1.75f.

        // char inicial = "R";
        // → "R" é String; para char, use 'R'.

        // boolean aprovado = "true";
        // → "true" é String; para boolean, use true sem aspas.

        /*
         * As linhas acima estão comentadas de propósito.
         *
         * Se forem descomentadas, o programa NÃO compila.
         *
         * Esse é um dos benefícios dos tipos: o erro é encontrado
         * antes de o programa executar.
         */


        // -------------------------------------------------
        // EXEMPLO 9 - REPRESENTANDO UM PRODUTO
        // -------------------------------------------------

        String nomeProduto = "Fone Bluetooth";
        String codigoProduto = "0045871";
        double valorUnitario = 199.90;
        int unidadesDisponiveis = 37;
        char classificacaoProduto = 'B';
        boolean freteGratis = true;

        System.out.println("Produto: " + nomeProduto);
        System.out.println("Código: " + codigoProduto);
        System.out.println("Valor unitário: R$ " + valorUnitario);
        System.out.println("Unidades disponíveis: " + unidadesDisponiveis);
        System.out.println("Classificação: " + classificacaoProduto);
        System.out.println("Frete grátis: " + freteGratis);

        /*
         * Observe a escolha de cada tipo:
         *
         * codigoProduto → String, porque começa com zero e não é
         *                 usado em cálculos.
         *
         * valorUnitario → double, porque possui centavos.
         *
         * unidadesDisponiveis → int, porque não existe meia unidade.
         *
         * classificacaoProduto → char, porque é um único código.
         *
         * freteGratis → boolean, porque a resposta é sim ou não.
         */
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Crie um programa que represente a ficha de um funcionário.
     *
     * Declare variáveis para:
     *
     * - nome completo;
     * - idade;
     * - salário;
     * - setor, representado por uma letra (A, B ou C);
     * - se o funcionário trabalha em home office;
     * - matrícula, que começa com zero (ex: 004512);
     * - total de horas trabalhadas desde a contratação.
     *
     * Exiba todas as informações.
     *
     *
     * Antes de escrever o código, responda:
     *
     * 1 → Qual tipo representa melhor cada informação?
     *
     * 2 → Por que a matrícula não deve ser um int?
     *
     * 3 → O salário deve ser int ou double? Por quê?
     *
     * 4 → O setor deve ser escrito com aspas simples ou duplas?
     *
     *
     * DESAFIO:
     *
     * Crie uma variável int com o valor 2147483647 e some 1.
     *
     * Antes de executar, tente prever o resultado.
     *
     * Depois, refaça usando long e compare as duas saídas.
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * O tamanho do boolean não é definido de forma exata pela
     * especificação do Java.
     *
     * Ele representa apenas uma informação (true ou false), mas a
     * quantidade de memória que ocupa depende da implementação da
     * JVM.
     *
     *
     * Outra curiosidade: como o char é armazenado como número, é
     * possível fazer operações com ele.
     *
     * char letra = 'A';
     * letra++;
     *
     * Agora letra vale:
     *
     * 'B'
     *
     * porque o número 65 ('A') passou a ser 66 ('B').
     *
     *
     * Por fim, nem toda linguagem exige declarar o tipo.
     *
     * Em Python, por exemplo, escrevemos apenas:
     *
     * idade = 28
     *
     * e o tipo é descoberto durante a execução (tipagem dinâmica).
     *
     * Em Java, o tipo é definido no código e conferido antes da
     * execução (tipagem estática).
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * O tipo de dado define qual informação uma variável pode
     * guardar, quanto espaço ela ocupa e quais operações podem ser
     * feitas com ela.
     *
     * Java possui 8 tipos primitivos:
     *
     * INTEIROS   → byte, short, int, long
     * DECIMAIS   → float, double
     * CARACTERE  → char
     * LÓGICO     → boolean
     *
     * E tipos por referência, como:
     *
     * String
     *
     *
     * Pontos principais:
     *
     * - int e double são os tipos padrão para números;
     *
     * - long precisa do sufixo L e float precisa do sufixo f;
     *
     * - char usa aspas simples e String usa aspas duplas;
     *
     * - true e false são escritos sem aspas;
     *
     * - conversões do menor para o maior são automáticas;
     *
     * - conversões do maior para o menor exigem casting e podem
     *   perder informação;
     *
     * - valores fora do limite causam overflow sem gerar erro.
     *
     *
     * Portanto:
     *
     * ESCOLHER O TIPO CERTO É ESCOLHER COMO O DADO SERÁ
     * REPRESENTADO.
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - Primitive Data Types:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/datatypes.html
     *
     * - Java Language Specification - Types, Values, and Variables:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html
     *
     * - Java Language Specification - Primitive Types and Values:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html#jls-4.2
     */
}