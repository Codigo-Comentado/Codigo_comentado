package a01_logica_de_programacao;
/**
 * A20 - Estruturas de Repetição
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A20
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Variáveis, Operadores Relacionais,
 *                 Operadores Aritméticos, Estruturas Condicionais
 * @proximos       while, do while, for
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A20_EstruturasDeRepeticao {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * Estruturas de repetição permitem que um programa execute o
     * mesmo bloco de instruções VÁRIAS VEZES, sem que seja preciso
     * escrever essas instruções várias vezes.
     *
     * Elas também são chamadas de LAÇOS ou LOOPS.
     *
     * Até agora, nossos programas seguiram dois tipos de fluxo:
     *
     * - sequencial: uma instrução após a outra;
     *
     * - condicional: escolher um caminho a partir de uma condição.
     *
     * Com as estruturas de repetição, surge um terceiro tipo:
     *
     * - repetitivo: voltar e executar o mesmo trecho novamente,
     *   enquanto for necessário.
     *
     *
     * Exemplo conceitual:
     *
     * Enquanto ainda houver clientes na fila:
     *
     *     atender o próximo cliente
     *
     *
     * Podemos imaginar:
     *
     *               existem clientes na fila?
     *                     |            ^
     *              +------+-----+      |
     *              |            |      |
     *            true         false    |
     *              |            |      |
     *              v            v      |
     *      atender cliente    fim      |
     *              |                   |
     *              +-------------------+
     *
     * Observe a seta voltando para a pergunta.
     *
     * É essa volta que caracteriza uma estrutura de repetição.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * Toda estrutura de repetição é formada por três elementos:
     *
     *
     * 1. UMA CONDIÇÃO
     *
     * Uma expressão booleana que decide se o bloco deve ser
     * executado mais uma vez.
     *
     * contador <= 5
     *
     *
     * 2. UM BLOCO DE INSTRUÇÕES
     *
     * O trecho de código que será repetido.
     *
     * System.out.println("Processando...");
     *
     *
     * 3. UMA FORMA DE MUDAR A CONDIÇÃO
     *
     * Alguma instrução que, em algum momento, faça a condição se
     * tornar false.
     *
     * contador = contador + 1;
     *
     *
     * A cada repetição, o programa:
     *
     * 1. verifica a condição;
     *
     * 2. se ela for true, executa o bloco;
     *
     * 3. volta para verificar a condição novamente;
     *
     * 4. quando ela se torna false, sai do laço e continua o
     *    programa.
     *
     *
     * Cada execução do bloco é chamada de ITERAÇÃO.
     *
     * Se o bloco foi executado 5 vezes, dizemos que o laço teve
     * 5 iterações.
     */


    /*
     * CONDIÇÃO DE PARADA
     * -------------------------------------------------------------
     * A condição de parada é o momento em que o laço deve terminar.
     *
     * Ela é o ponto mais importante de qualquer estrutura de
     * repetição.
     *
     * Exemplos:
     *
     * - repetir até contar 10 itens;
     *
     * - repetir até o usuário digitar 0;
     *
     * - repetir até o saldo acabar;
     *
     * - repetir até a senha correta ser digitada.
     *
     *
     * Antes de escrever qualquer laço, faça duas perguntas:
     *
     * "Quando este laço deve parar?"
     *
     * "O que, dentro do laço, faz ele chegar a esse ponto?"
     *
     * Se a segunda pergunta não tiver resposta, o laço nunca vai
     * terminar.
     */


    /*
     * VARIÁVEL DE CONTROLE
     * -------------------------------------------------------------
     * Em muitos laços, utilizamos uma variável apenas para controlar
     * quantas vezes o bloco já foi executado.
     *
     * Ela é chamada de VARIÁVEL DE CONTROLE ou CONTADOR.
     *
     * Um laço controlado por contador costuma ter:
     *
     * INÍCIO    → int contador = 1;
     *
     * CONDIÇÃO  → contador <= 5
     *
     * ATUALIZAÇÃO → contador = contador + 1;
     *
     *
     * Acompanhando a execução:
     *
     * contador = 1 → 1 <= 5 → true  → executa
     * contador = 2 → 2 <= 5 → true  → executa
     * contador = 3 → 3 <= 5 → true  → executa
     * contador = 4 → 4 <= 5 → true  → executa
     * contador = 5 → 5 <= 5 → true  → executa
     * contador = 6 → 6 <= 5 → false → sai do laço
     *
     * Resultado: 5 iterações.
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Imagine que precisamos exibir os números de 1 a 5.
     *
     * Sem uma estrutura de repetição:
     *
     * System.out.println(1);
     * System.out.println(2);
     * System.out.println(3);
     * System.out.println(4);
     * System.out.println(5);
     *
     * Funciona.
     *
     * Mas e se precisarmos exibir de 1 a 1000?
     *
     * Seriam 1000 linhas praticamente iguais.
     *
     *
     * E existem situações piores: quando NÃO sabemos quantas vezes
     * algo vai se repetir.
     *
     * Por exemplo:
     *
     * - pedir a senha até o usuário acertar;
     *
     * - ler produtos até o caixa encerrar a compra;
     *
     * - processar pedidos enquanto existirem pedidos na fila.
     *
     * Não há como escrever "a quantidade certa" de linhas, porque
     * essa quantidade só é conhecida durante a execução.
     *
     *
     * As estruturas de repetição existem para:
     *
     * - evitar código duplicado;
     *
     * - permitir repetições cuja quantidade só é conhecida durante
     *   a execução;
     *
     * - tornar o programa fácil de alterar: para repetir 1000 vezes
     *   em vez de 5, basta mudar a condição.
     */


    /*
     * AS ESTRUTURAS DE REPETIÇÃO DO JAVA
     * -------------------------------------------------------------
     * O Java possui três estruturas principais de repetição, cada
     * uma estudada em uma aula própria:
     *
     *
     * while
     *
     * → repete ENQUANTO a condição for verdadeira.
     *
     * → a condição é verificada ANTES de cada execução.
     *
     *
     * do while
     *
     * → executa o bloco PELO MENOS UMA VEZ.
     *
     * → a condição é verificada DEPOIS de cada execução.
     *
     *
     * for
     *
     * → reúne início, condição e atualização em uma única linha.
     *
     * → muito utilizado quando a quantidade de repetições é
     *   conhecida.
     *
     *
     * Nesta aula, os exemplos utilizam o while, a estrutura mais
     * simples, apenas para demonstrar o conceito de repetição.
     *
     * Os detalhes de cada estrutura serão estudados nas próximas
     * aulas.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Utilize estruturas de repetição quando:
     *
     * - a mesma ação precisar ser executada várias vezes;
     *
     * - a quantidade de repetições depender de um valor;
     *
     * - a quantidade de repetições só for conhecida durante a
     *   execução;
     *
     * - for necessário percorrer vários dados, um de cada vez.
     *
     *
     * É muito comum utilizar laços para:
     *
     * - contar;
     * - somar vários valores;
     * - calcular médias;
     * - exibir listas e tabelas;
     * - repetir menus;
     * - validar entradas do usuário;
     * - processar filas e pedidos.
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     * Evite um laço quando:
     *
     * - a ação acontece apenas uma vez;
     *
     * - a condição de parada não está clara;
     *
     * - o número de repetições é muito pequeno e fixo, e o laço
     *   deixaria o código mais difícil de ler do que duas ou três
     *   linhas simples.
     *
     *
     * Também é importante evitar colocar dentro do laço instruções
     * que não precisam ser repetidas.
     *
     * Se um valor é calculado uma única vez, calcule-o ANTES do
     * laço, e não em todas as iterações.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Evitam a repetição manual de código.
     * - Permitem repetições de quantidade desconhecida.
     * - Facilitam alterações: basta mudar a condição.
     * - Deixam o código menor e mais organizado.
     * - São a base para trabalhar com vários dados.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - Uma condição de parada errada pode gerar um laço infinito.
     * - Erros de limite podem gerar uma repetição a mais ou a
     *   menos.
     * - Laços com muitas instruções ficam difíceis de acompanhar.
     * - Instruções desnecessárias dentro do laço são executadas
     *   muitas vezes, deixando o programa mais lento.
     */


    /*
     * ACUMULADORES
     * -------------------------------------------------------------
     * Além de contar, os laços são muito usados para ACUMULAR
     * valores.
     *
     * Um acumulador é uma variável que guarda um total que cresce
     * a cada iteração.
     *
     * Exemplo conceitual: somar as vendas de 3 dias.
     *
     * int dia = 1;
     * double totalVendas = 0.0;
     *
     * enquanto dia <= 3:
     *     totalVendas = totalVendas + vendaDoDia;
     *     dia = dia + 1;
     *
     *
     * Observe que o acumulador começa em 0.0, ANTES do laço.
     *
     * Se ele fosse declarado DENTRO do laço, voltaria a zero em
     * todas as iterações e o total nunca seria acumulado.
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. DEFINA A CONDIÇÃO DE PARADA ANTES DE ESCREVER O LAÇO
     *
     * Saiba exatamente quando e por que o laço vai terminar.
     *
     *
     * 2. GARANTA QUE A CONDIÇÃO MUDE
     *
     * Toda iteração deve aproximar o laço do seu fim.
     *
     *
     * 3. USE NOMES CLAROS
     *
     * Prefira:
     *
     * int numeroParcela = 1;
     *
     * em vez de:
     *
     * int x = 1;
     *
     *
     * 4. INICIALIZE CONTADORES E ACUMULADORES FORA DO LAÇO
     *
     * Assim eles não são reiniciados a cada repetição.
     *
     *
     * 5. CONFIRA O PRIMEIRO E O ÚLTIMO VALOR
     *
     * Simule mentalmente a primeira e a última iteração.
     *
     * É nos limites que acontecem a maior parte dos erros.
     *
     *
     * 6. MANTENHA O BLOCO PEQUENO
     *
     * Quanto menor o bloco repetido, mais fácil acompanhar o que
     * acontece em cada iteração.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. ESQUECER DE ATUALIZAR A CONDIÇÃO (LAÇO INFINITO)
     *
     * Exemplo:
     *
     * int contador = 1;
     *
     * while (contador <= 5) {
     *     System.out.println("Contador: " + contador);
     * }
     *
     * O contador nunca muda.
     *
     * A condição:
     *
     * 1 <= 5
     *
     * é true para sempre.
     *
     * O programa exibe "Contador: 1" sem parar e nunca chega ao
     * restante do código.
     *
     * O código compila.
     *
     * O problema é de LÓGICA: o laço não possui uma forma de
     * chegar à condição de parada.
     */


    /*
     * 2. ATUALIZAR A VARIÁVEL NA DIREÇÃO ERRADA
     * -------------------------------------------------------------
     * Exemplo:
     *
     * int contador = 1;
     *
     * while (contador <= 5) {
     *     System.out.println("Contador: " + contador);
     *     contador = contador - 1;
     * }
     *
     * O contador muda, mas se AFASTA do limite:
     *
     * 1, 0, -1, -2, -3...
     *
     * A condição continua true e o laço também se torna infinito.
     */


    /*
     * 3. ERRAR O LIMITE DA CONDIÇÃO
     * -------------------------------------------------------------
     * Exemplo:
     *
     * int contador = 1;
     *
     * while (contador < 5) {
     *     ...
     *     contador = contador + 1;
     * }
     *
     * Se o objetivo era repetir 5 vezes, este laço repete apenas 4:
     *
     * 1, 2, 3, 4
     *
     * Com contador = 5:
     *
     * 5 < 5 → false
     *
     * A diferença entre < e <= muda a quantidade de iterações.
     */


    /*
     * 4. REINICIAR O ACUMULADOR DENTRO DO LAÇO
     * -------------------------------------------------------------
     * Exemplo:
     *
     * while (dia <= 3) {
     *     double totalVendas = 0.0;
     *     totalVendas = totalVendas + 100.0;
     *     dia = dia + 1;
     * }
     *
     * A cada iteração, totalVendas volta a ser 0.0.
     *
     * Além disso, como foi declarado dentro do bloco, ele não pode
     * ser usado depois do laço.
     *
     * O acumulador deve ser declarado ANTES do laço.
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine um atleta correndo em uma pista de atletismo.
     *
     * O treinador diz:
     *
     * "Dê 4 voltas na pista."
     *
     * O atleta:
     *
     * 1. confere quantas voltas já deu;
     *
     * 2. se ainda não completou 4, dá mais uma volta;
     *
     * 3. ao passar pela linha de chegada, soma 1 ao número de
     *    voltas;
     *
     * 4. quando completa 4 voltas, para.
     *
     *
     * Comparando com um laço:
     *
     * - cada volta é uma ITERAÇÃO;
     *
     * - o número de voltas dadas é a VARIÁVEL DE CONTROLE;
     *
     * - "completei 4 voltas?" é a CONDIÇÃO DE PARADA;
     *
     * - passar pela linha de chegada é a ATUALIZAÇÃO.
     *
     *
     * E o laço infinito?
     *
     * É um atleta que nunca conta as voltas que dá.
     *
     * Como o número de voltas nunca muda, ele nunca descobre que já
     * pode parar.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - SEM ESTRUTURA DE REPETIÇÃO
        // -------------------------------------------------

        System.out.println("Enviando lembrete para o cliente 1");
        System.out.println("Enviando lembrete para o cliente 2");
        System.out.println("Enviando lembrete para o cliente 3");

        /*
         * Funciona para 3 clientes.
         *
         * Mas, para 500 clientes, seriam 500 linhas quase iguais.
         *
         * E se a quantidade de clientes mudar, o código precisa ser
         * reescrito.
         */


        // -------------------------------------------------
        // EXEMPLO 2 - COM ESTRUTURA DE REPETIÇÃO
        // -------------------------------------------------

        int numeroCliente = 1;

        while (numeroCliente <= 3) {
            System.out.println(
                    "Lembrete enviado para o cliente " + numeroCliente
            );
            numeroCliente = numeroCliente + 1;
        }

        /*
         * O mesmo resultado, com uma única instrução de envio.
         *
         * Para 500 clientes, bastaria alterar a condição para:
         *
         * numeroCliente <= 500
         *
         * A sintaxe do while será estudada em detalhes na próxima
         * aula. Aqui, o importante é observar:
         *
         * INÍCIO      → numeroCliente = 1
         * CONDIÇÃO    → numeroCliente <= 3
         * ATUALIZAÇÃO → numeroCliente = numeroCliente + 1
         */


        // -------------------------------------------------
        // EXEMPLO 3 - ACOMPANHANDO AS ITERAÇÕES
        // -------------------------------------------------

        int contador = 1;

        while (contador <= 5) {
            System.out.println(
                    "Iteração " + contador + ": " + contador + " <= 5 → true"
            );
            contador = contador + 1;
        }

        System.out.println(
                "Com contador = " + contador + ": " + contador
                        + " <= 5 → false. Fim do laço."
        );

        /*
         * O laço executou 5 iterações.
         *
         * Depois da última, o contador vale 6 e a condição se torna
         * false.
         */


        // -------------------------------------------------
        // EXEMPLO 4 - ACUMULANDO VALORES
        // -------------------------------------------------

        int diaSemana = 1;
        double vendaDiaria = 350.0;
        double totalVendas = 0.0;

        while (diaSemana <= 5) {
            totalVendas = totalVendas + vendaDiaria;
            diaSemana = diaSemana + 1;
        }

        System.out.println("Total de vendas em 5 dias: R$ " + totalVendas);

        /*
         * totalVendas é um ACUMULADOR.
         *
         * Ele foi declarado ANTES do laço, começando em 0.0.
         *
         * A cada iteração, recebe mais 350.0:
         *
         * 350.0 → 700.0 → 1050.0 → 1400.0 → 1750.0
         */


        // -------------------------------------------------
        // EXEMPLO 5 - REPETIÇÃO QUE DEPENDE DE UM VALOR
        // -------------------------------------------------

        double saldoCartao = 50.0;
        double valorPassagem = 4.5;
        int passagensPagas = 0;

        while (saldoCartao >= valorPassagem) {
            saldoCartao = saldoCartao - valorPassagem;
            passagensPagas = passagensPagas + 1;
        }

        System.out.println("Passagens pagas: " + passagensPagas);
        System.out.println("Saldo restante: R$ " + saldoCartao);

        /*
         * Aqui não escrevemos quantas vezes o laço deve repetir.
         *
         * A quantidade depende do saldo:
         *
         * o laço continua enquanto houver saldo para mais uma
         * passagem.
         *
         * Resultado: 11 passagens e R$ 0.5 de saldo.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - REPETIÇÃO CONTROLADA
        // -------------------------------------------------

        int parcelaAtual = 1;
        int totalParcelas = 4;

        while (parcelaAtual <= totalParcelas) {
            System.out.println(
                    "Exemplo correto: parcela " + parcelaAtual + " de "
                            + totalParcelas + " registrada"
            );
            parcelaAtual = parcelaAtual + 1;
        }

        System.out.println(
                "Exemplo correto: todas as parcelas foram registradas"
        );

        /*
         * O laço possui início, condição e fim claros:
         *
         * INÍCIO      → parcelaAtual = 1
         *
         * CONDIÇÃO    → parcelaAtual <= totalParcelas
         *
         * ATUALIZAÇÃO → parcelaAtual = parcelaAtual + 1
         *
         * FIM         → quando parcelaAtual chega a 5
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - LAÇO INFINITO
        // -------------------------------------------------

        // int tentativa = 1;
        //
        // while (tentativa <= 3) {
        //     System.out.println("Tentativa " + tentativa);
        // }

        /*
         * O código acima está comentado de propósito.
         *
         * Se for executado, o programa NUNCA termina.
         *
         * Por quê?
         *
         * tentativa começa em 1.
         *
         * A condição pergunta:
         *
         * 1 <= 3 → true
         *
         * O bloco exibe "Tentativa 1" e volta para a condição.
         *
         * Como nenhuma instrução altera tentativa, a pergunta é
         * sempre a mesma:
         *
         * 1 <= 3 → true
         *
         * O programa fica preso exibindo "Tentativa 1" para sempre e
         * nenhuma instrução depois do laço é executada.
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador.
         *
         * O erro está na lógica: faltou a atualização
         *
         * tentativa = tentativa + 1;
         *
         * Se você executar um laço infinito por engano, interrompa o
         * programa pela IDE ou pressione Ctrl + C no terminal.
         */


        // ✔ FORMA ADEQUADA PARA O CASO ANTERIOR

        int tentativa = 1;

        while (tentativa <= 3) {
            System.out.println("Tentativa " + tentativa);
            tentativa = tentativa + 1;
        }

        /*
         * Com a atualização, tentativa assume os valores:
         *
         * 1 → 2 → 3 → 4
         *
         * Com 4, a condição 4 <= 3 é false e o laço termina.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - LIMITE DA CONDIÇÃO
        // -------------------------------------------------

        int lembreteEnviado = 1;

        while (lembreteEnviado < 3) {
            System.out.println(
                    "Exemplo incorreto: lembrete " + lembreteEnviado
                            + " enviado"
            );
            lembreteEnviado = lembreteEnviado + 1;
        }

        /*
         * O objetivo era enviar 3 lembretes.
         *
         * Porém, foram enviados apenas 2:
         *
         * 1 < 3 → true
         * 2 < 3 → true
         * 3 < 3 → false
         *
         * Para incluir o 3, a condição correta seria:
         *
         * lembreteEnviado <= 3
         */


        // -------------------------------------------------
        // EXEMPLO 6 - CONTINUIDADE DO PROGRAMA
        // -------------------------------------------------

        int caixaConferida = 1;

        while (caixaConferida <= 3) {
            System.out.println("Conferindo caixa " + caixaConferida);
            caixaConferida = caixaConferida + 1;
        }

        System.out.println("Conferência do estoque concluída");

        /*
         * Quando a condição se torna false, o laço termina e o
         * programa continua normalmente a partir da instrução
         * seguinte.
         */
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Crie um programa que simule o envio de notificações.
     *
     * Utilize:
     *
     * int totalNotificacoes = 6;
     *
     * O programa deve exibir:
     *
     * "Notificação 1 enviada"
     * "Notificação 2 enviada"
     * ...
     * "Notificação 6 enviada"
     *
     * Ao final, exiba:
     *
     * "Envio concluído"
     *
     *
     * Antes de escrever o código, responda:
     *
     * 1 → Qual será o valor inicial da variável de controle?
     *
     * 2 → Qual será a condição de parada?
     *
     * 3 → Qual instrução vai aproximar o laço do fim?
     *
     * 4 → O que aconteceria se essa instrução fosse esquecida?
     *
     *
     * DESAFIO:
     *
     * Um cofrinho começa com R$ 0.0.
     *
     * Todo mês são depositados R$ 150.0.
     *
     * Utilize um laço para descobrir quantos meses são necessários
     * para juntar pelo menos R$ 1000.0.
     *
     * Exiba o total de meses e o valor final do cofrinho.
     *
     * Antes de executar, tente prever:
     *
     * - quantas iterações o laço terá;
     *
     * - qual será o valor do cofrinho ao final.
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * Nem todo laço infinito é um erro.
     *
     * Alguns programas são feitos para executar sem parar, como:
     *
     * - servidores que aguardam requisições;
     *
     * - sistemas de monitoramento;
     *
     * - o próprio sistema operacional, que espera ações do usuário.
     *
     * Nesses casos, o laço é infinito de propósito, e o programa
     * possui outras formas de ser encerrado.
     *
     *
     * Outra curiosidade: a palavra ITERAÇÃO vem do latim "iterare",
     * que significa "repetir".
     *
     * Não confunda com INTERAÇÃO (com "n"), que é a ação entre
     * pessoas ou sistemas.
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * Estruturas de repetição executam o mesmo bloco de instruções
     * várias vezes.
     *
     * Todo laço precisa de:
     *
     * - uma CONDIÇÃO, que decide se o bloco será repetido;
     *
     * - um BLOCO, que será executado em cada iteração;
     *
     * - uma ATUALIZAÇÃO, que aproxima o laço da condição de parada.
     *
     *
     * Cada execução do bloco é uma ITERAÇÃO.
     *
     * Contadores controlam quantas vezes o laço executou.
     *
     * Acumuladores guardam totais e devem ser declarados ANTES do
     * laço.
     *
     *
     * Sem atualização, a condição nunca muda e o laço se torna
     * INFINITO.
     *
     *
     * O Java possui três estruturas de repetição:
     *
     * while    → verifica a condição antes de cada execução
     *
     * do while → executa pelo menos uma vez
     *
     * for      → reúne início, condição e atualização em uma linha
     *
     *
     * Portanto:
     *
     * TODO LAÇO PRECISA DE UM CAMINHO ATÉ O FIM.
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - Control Flow Statements:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/flow.html
     *
     * - Documentação oficial - The while and do-while Statements:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/while.html
     *
     * - Java Language Specification - Statements:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html
     */
}
