package a01_logica_de_programacao;
/**
 * A23 - for
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A23
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Operadores Relacionais, Estruturas de Repetição,
 *                 while, do while
 * @proximos       break, continue
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A23_For {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * O for é uma estrutura de repetição que reúne, em uma única
     * linha, as três partes de um laço controlado por contador:
     *
     * - a inicialização;
     * - a condição;
     * - a atualização.
     *
     *
     * Na aula de while, escrevemos:
     *
     * int contador = 1;
     *
     * while (contador <= 5) {
     *     System.out.println(contador);
     *     contador = contador + 1;
     * }
     *
     * As três partes estão espalhadas em linhas diferentes.
     *
     *
     * Com o for, o mesmo laço fica assim:
     *
     * for (int contador = 1; contador <= 5; contador++) {
     *     System.out.println(contador);
     * }
     *
     * Tudo o que controla a repetição está visível na primeira
     * linha.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * A estrutura básica é:
     *
     * for (inicializacao; condicao; atualizacao) {
     *
     *     // Executado enquanto a condição for true.
     *
     * }
     *
     *
     * As três partes ficam entre parênteses, separadas por PONTO E
     * VÍRGULA.
     *
     *
     * 1. INICIALIZAÇÃO
     *
     * int i = 1
     *
     * → cria e define o valor inicial da variável de controle.
     *
     *
     * 2. CONDIÇÃO
     *
     * i <= 5
     *
     * → decide se o bloco será executado mais uma vez.
     *
     *
     * 3. ATUALIZAÇÃO
     *
     * i++
     *
     * → altera a variável de controle ao final de cada iteração.
     */


    /*
     * A ORDEM DE EXECUÇÃO
     * -------------------------------------------------------------
     * Apesar de as três partes estarem na mesma linha, elas NÃO são
     * executadas ao mesmo tempo.
     *
     * A ordem é:
     *
     * 1. inicialização → executada UMA ÚNICA VEZ, no início;
     *
     * 2. condição      → testada ANTES de cada iteração;
     *
     * 3. bloco         → executado se a condição for true;
     *
     * 4. atualização   → executada ao FINAL de cada iteração;
     *
     * 5. volta para o passo 2.
     *
     *
     * Acompanhando:
     *
     * for (int i = 1; i <= 3; i++) {
     *     System.out.println(i);
     * }
     *
     * i = 1          → inicialização (só uma vez)
     * 1 <= 3 → true  → exibe 1 → i++ → i = 2
     * 2 <= 3 → true  → exibe 2 → i++ → i = 3
     * 3 <= 3 → true  → exibe 3 → i++ → i = 4
     * 4 <= 3 → false → sai do for
     *
     *
     * Observe que, assim como no while, a condição é testada ANTES
     * do bloco. Se ela já começar falsa, o bloco não é executado
     * nenhuma vez.
     */


    /*
     * O OPERADOR ++
     * -------------------------------------------------------------
     * Na atualização do for, é muito comum encontrarmos:
     *
     * i++
     *
     * Ele é uma forma curta de escrever:
     *
     * i = i + 1
     *
     * Da mesma forma:
     *
     * i--
     *
     * é uma forma curta de:
     *
     * i = i - 1
     *
     *
     * Para passos diferentes de 1, podemos escrever a atualização
     * por completo:
     *
     * i = i + 2
     *
     * Os operadores de incremento e decremento serão estudados em
     * detalhes no Módulo 2. Por enquanto, basta saber que i++ soma 1
     * e i-- subtrai 1.
     */


    /*
     * FLUXO DE EXECUÇÃO
     * -------------------------------------------------------------
     *
     *            inicialização (uma vez)
     *                      |
     *                      v
     *          +------> condição?
     *          |        /       \
     *          |     true       false
     *          |      |           |
     *          |      v           v
     *          |    bloco     continua após o for
     *          |      |
     *          |      v
     *          +-- atualização
     *
     * A inicialização fica FORA do ciclo.
     *
     * O ciclo é: condição → bloco → atualização → condição...
     */


    /*
     * FOR E WHILE
     * -------------------------------------------------------------
     * Todo for pode ser reescrito como while, e vice-versa.
     *
     * FOR:
     *
     * for (int i = 1; i <= 5; i++) {
     *     System.out.println(i);
     * }
     *
     * WHILE EQUIVALENTE:
     *
     * int i = 1;
     *
     * while (i <= 5) {
     *     System.out.println(i);
     *     i++;
     * }
     *
     *
     * Então, quando usar cada um?
     *
     * QUANTIDADE DE REPETIÇÕES CONHECIDA → for
     *
     * (contar de 1 a 10, repetir 12 parcelas, gerar 5 tabelas)
     *
     *
     * QUANTIDADE DESCONHECIDA, DEPENDE DE UMA CONDIÇÃO → while
     *
     * (ler até o usuário digitar 0, pagar enquanto houver saldo)
     *
     *
     * PRECISA EXECUTAR PELO MENOS UMA VEZ → do while
     *
     * (menus, validação de entrada)
     */


    /*
     * A VARIÁVEL DE CONTROLE SÓ EXISTE DENTRO DO FOR
     * -------------------------------------------------------------
     * Quando a variável é declarada na inicialização do for:
     *
     * for (int i = 1; i <= 3; i++) {
     *     ...
     * }
     *
     * ela só existe DENTRO do for.
     *
     * Tentar usá-la depois:
     *
     * System.out.println(i);
     *
     * gera ERRO DE COMPILAÇÃO:
     *
     * cannot find symbol
     *
     *
     * Na maioria das vezes, isso é uma vantagem: a variável de
     * controle não "vaza" para o restante do código.
     *
     * Se o valor for necessário depois do laço, a variável deve ser
     * declarada ANTES do for.
     *
     * O assunto será aprofundado na aula de Escopo de Variáveis.
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Laços controlados por contador são extremamente comuns.
     *
     * No while, as três partes desse tipo de laço ficam espalhadas:
     *
     * - a inicialização antes do laço;
     * - a condição no while;
     * - a atualização no fim do bloco.
     *
     * Em blocos maiores, é fácil esquecer a atualização ou perder a
     * inicialização de vista.
     *
     *
     * O for existe para concentrar todo o controle da repetição em
     * um único lugar.
     *
     * Ao ler a primeira linha, já sabemos:
     *
     * - de onde a contagem começa;
     * - até onde vai;
     * - como avança.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Utilize for quando:
     *
     * - a quantidade de repetições é conhecida antes do laço;
     *
     * - existe uma variável de controle que avança de forma
     *   regular;
     *
     * - é preciso contar em ordem crescente ou decrescente;
     *
     * - é preciso percorrer uma sequência de posições.
     *
     *
     * É muito comum utilizar for para:
     *
     * - contagens;
     * - tabuadas;
     * - parcelas;
     * - somatórios de 1 até N;
     * - percorrer vetores (estudados mais adiante no roadmap).
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     *
     * 1. QUANDO A QUANTIDADE DE REPETIÇÕES É DESCONHECIDA
     *
     * Leituras até um sinalizador, tentativas até acertar ou
     * consumo de saldo são situações em que o while deixa a regra
     * mais clara.
     *
     *
     * 2. QUANDO O BLOCO PRECISA EXECUTAR PELO MENOS UMA VEZ
     *
     * Nesse caso, use do while.
     *
     *
     * 3. QUANDO A VARIÁVEL DE CONTROLE É ALTERADA DENTRO DO BLOCO
     *
     * Alterar o contador dentro do bloco, além da atualização,
     * torna o laço imprevisível. Se isso for necessário, o while
     * provavelmente é a estrutura mais adequada.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Reúne inicialização, condição e atualização em uma linha.
     * - Deixa claro quantas vezes o laço vai repetir.
     * - Dificulta esquecer a atualização.
     * - A variável de controle fica restrita ao laço.
     * - Ideal para contagens crescentes e decrescentes.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - Menos natural para repetições de quantidade desconhecida.
     * - Erros de limite (< ou <=) geram uma repetição a mais ou a
     *   menos.
     * - Uma atualização na direção errada gera laço infinito.
     * - A variável declarada no for não pode ser usada depois dele.
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. NÃO ALTERE A VARIÁVEL DE CONTROLE DENTRO DO BLOCO
     *
     * Deixe que apenas a atualização do for modifique o contador.
     *
     *
     * 2. CONFIRA O PRIMEIRO E O ÚLTIMO VALOR
     *
     * Pergunte:
     *
     * "Qual é o primeiro valor exibido?"
     *
     * "Qual é o último valor exibido?"
     *
     * É nos limites que acontecem os erros de off-by-one.
     *
     *
     * 3. ESCOLHA UM PADRÃO DE LIMITE E MANTENHA
     *
     * Para repetir N vezes, dois padrões comuns são:
     *
     * for (int i = 1; i <= N; i++)   → conta de 1 a N
     *
     * for (int i = 0; i < N; i++)    → conta de 0 a N - 1
     *
     * Os dois repetem N vezes. O segundo será muito usado com
     * vetores, que começam na posição 0.
     *
     *
     * 4. USE NOMES CLAROS QUANDO O CONTADOR TIVER SIGNIFICADO
     *
     * i é aceito por convenção para contadores simples.
     *
     * Quando o contador representa algo, prefira nomes como:
     *
     * numeroParcela, mes, andar
     *
     *
     * 5. NÃO COLOQUE PONTO E VÍRGULA APÓS OS PARÊNTESES
     *
     * for (int i = 1; i <= 5; i++); {
     *     ...
     * }
     *
     * O ; cria um for com bloco vazio, assim como no while.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. ERRO DE OFF-BY-ONE (UM A MAIS OU UM A MENOS)
     *
     * "Off-by-one" significa "errado por um".
     *
     * Exemplo:
     *
     * Objetivo: exibir de 1 a 10.
     *
     * for (int i = 1; i < 10; i++) {
     *     System.out.println(i);
     * }
     *
     * Resultado: 1 a 9.
     *
     * Com i = 10:
     *
     * 10 < 10 → false
     *
     * O número 10 ficou de fora.
     *
     *
     * O erro contrário também acontece:
     *
     * Objetivo: repetir 5 vezes.
     *
     * for (int i = 0; i <= 5; i++) {
     *     ...
     * }
     *
     * Resultado: 6 repetições (0, 1, 2, 3, 4 e 5).
     *
     * O código compila.
     *
     * O problema é de LIMITE.
     */


    /*
     * 2. ESQUECER A ATUALIZAÇÃO
     * -------------------------------------------------------------
     * Exemplo:
     *
     * for (int i = 1; i <= 5; ) {
     *     System.out.println(i);
     * }
     *
     * A atualização está vazia.
     *
     * i continua valendo 1 para sempre.
     *
     * 1 <= 5 → true, sempre.
     *
     * O laço é INFINITO.
     */


    /*
     * 3. ATUALIZAR NA DIREÇÃO ERRADA
     * -------------------------------------------------------------
     * Exemplo:
     *
     * Objetivo: contagem regressiva de 10 até 1.
     *
     * for (int i = 10; i >= 1; i++) {
     *     System.out.println(i);
     * }
     *
     * i AUMENTA: 10, 11, 12, 13...
     *
     * A condição i >= 1 continua true por mais de 2 bilhões de
     * iterações. O laço só termina quando i passa do limite do int
     * e "dá a volta" para um valor negativo (overflow, visto em
     * Tipos de Dados).
     *
     * Na prática, o programa parece travado.
     *
     * Para uma contagem regressiva, a atualização deve ser:
     *
     * i--
     */


    /*
     * 4. USAR A VARIÁVEL DO FOR DEPOIS DO LAÇO
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * for (int i = 1; i <= 3; i++) {
     *     ...
     * }
     *
     * System.out.println("Último valor: " + i);
     *
     * Resultado:
     *
     * cannot find symbol
     *
     * A variável i só existe dentro do for.
     */


    /*
     * 5. SEPARAR AS PARTES COM VÍRGULA
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * for (int i = 1, i <= 5, i++) {
     *     ...
     * }
     *
     * As três partes do for são separadas por PONTO E VÍRGULA:
     *
     * for (int i = 1; i <= 5; i++)
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine um treino de academia com a ficha:
     *
     * "Agachamento: 4 séries."
     *
     * Antes de começar, você já sabe:
     *
     * - por onde começa: série 1;
     *
     * - até onde vai: série 4;
     *
     * - como avança: uma série de cada vez.
     *
     *
     * O for funciona da mesma forma:
     *
     * for (int serie = 1; serie <= 4; serie++)
     *
     * - int serie = 1 → começar pela primeira série;
     *
     * - serie <= 4    → continuar enquanto não passar da quarta;
     *
     * - serie++       → avançar para a próxima série.
     *
     *
     * O while seria um treino do tipo:
     *
     * "Faça agachamentos até cansar."
     *
     * Você não sabe de antemão quantas repetições vai fazer.
     *
     *
     * E o off-by-one?
     *
     * É terminar o treino achando que fez 4 séries, quando na
     * verdade fez 3, porque começou a contar do zero.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - CONTAGEM DE 1 A 10
        // -------------------------------------------------

        for (int numero = 1; numero <= 10; numero++) {
            System.out.print(numero + " ");
        }

        System.out.println();

        /*
         * Resultado:
         *
         * 1 2 3 4 5 6 7 8 9 10
         *
         * print (sem ln) mantém os números na mesma linha.
         *
         * O println() vazio no final apenas quebra a linha.
         */


        // -------------------------------------------------
        // EXEMPLO 2 - A MESMA CONTAGEM COM WHILE
        // -------------------------------------------------

        int numeroWhile = 1;

        while (numeroWhile <= 10) {
            System.out.print(numeroWhile + " ");
            numeroWhile++;
        }

        System.out.println();

        /*
         * O resultado é idêntico.
         *
         * Compare:
         *
         * for   → início, condição e atualização na mesma linha;
         *
         * while → início antes do laço, atualização dentro do bloco.
         *
         * Para uma contagem com início e fim conhecidos, o for deixa
         * a regra mais visível.
         */


        // -------------------------------------------------
        // EXEMPLO 3 - CONTAGEM DECRESCENTE
        // -------------------------------------------------

        for (int segundos = 5; segundos >= 1; segundos--) {
            System.out.println("Encerrando em " + segundos + "...");
        }

        System.out.println("Sessão encerrada");

        /*
         * Inicialização → segundos = 5
         *
         * Condição      → segundos >= 1
         *
         * Atualização   → segundos-- (diminui 1)
         *
         * 5, 4, 3, 2, 1 → exibidos
         *
         * 0 >= 1 → false → fim do laço
         */


        // -------------------------------------------------
        // EXEMPLO 4 - PASSO DIFERENTE DE 1
        // -------------------------------------------------

        for (int numeroPar = 0; numeroPar <= 10; numeroPar = numeroPar + 2) {
            System.out.print(numeroPar + " ");
        }

        System.out.println();

        /*
         * Resultado:
         *
         * 0 2 4 6 8 10
         *
         * A atualização soma 2 a cada iteração.
         */


        // -------------------------------------------------
        // EXEMPLO 5 - TABUADA
        // -------------------------------------------------

        int numeroTabuada = 7;

        for (int multiplicador = 1; multiplicador <= 10; multiplicador++) {
            int resultado = numeroTabuada * multiplicador;
            System.out.println(
                    numeroTabuada + " x " + multiplicador + " = " + resultado
            );
        }

        /*
         * A quantidade de repetições é conhecida: 10.
         *
         * Esse é um cenário típico para o for.
         */


        // -------------------------------------------------
        // EXEMPLO 6 - PARCELAS DE UMA COMPRA
        // -------------------------------------------------

        double valorCompra = 1200.0;
        int quantidadeParcelas = 4;
        double valorParcela = valorCompra / quantidadeParcelas;

        for (int parcela = 1; parcela <= quantidadeParcelas; parcela++) {
            System.out.println(
                    "Parcela " + parcela + "/" + quantidadeParcelas + ": R$ "
                            + valorParcela
            );
        }

        /*
         * O valor da parcela foi calculado ANTES do for.
         *
         * Como ele não muda, não precisa ser recalculado em cada
         * iteração.
         */


        // -------------------------------------------------
        // EXEMPLO 7 - SOMATÓRIO
        // -------------------------------------------------

        int limiteSoma = 100;
        int somaTotal = 0;

        for (int valor = 1; valor <= limiteSoma; valor++) {
            somaTotal = somaTotal + valor;
        }

        System.out.println("Soma de 1 até " + limiteSoma + ": " + somaTotal);

        /*
         * somaTotal é um ACUMULADOR declarado antes do for.
         *
         * 1 + 2 + 3 + ... + 100 = 5050
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - REPETIR UM NÚMERO EXATO DE VEZES
        // -------------------------------------------------

        int totalConvites = 5;

        for (int convite = 1; convite <= totalConvites; convite++) {
            System.out.println(
                    "Exemplo correto: convite " + convite + " de "
                            + totalConvites + " enviado"
            );
        }

        /*
         * Primeiro valor: 1
         *
         * Último valor: 5
         *
         * Total: 5 repetições, exatamente como esperado.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - OFF-BY-ONE (UM A MENOS)
        // -------------------------------------------------

        int totalIngressos = 5;

        for (int ingresso = 1; ingresso < totalIngressos; ingresso++) {
            System.out.println(
                    "Exemplo incorreto: ingresso " + ingresso + " emitido"
            );
        }

        /*
         * O objetivo era emitir 5 ingressos.
         *
         * Foram emitidos apenas 4:
         *
         * 1, 2, 3, 4
         *
         * Com ingresso = 5:
         *
         * 5 < 5 → false
         *
         * O último ingresso ficou de fora.
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador.
         *
         * O erro está no limite: começando em 1, a condição deveria
         * ser:
         *
         * ingresso <= totalIngressos
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - OFF-BY-ONE (UM A MAIS)
        // -------------------------------------------------

        int totalVagas = 3;

        for (int vaga = 0; vaga <= totalVagas; vaga++) {
            System.out.println(
                    "Exemplo incorreto: vaga " + vaga + " reservada"
            );
        }

        /*
         * O objetivo era reservar 3 vagas.
         *
         * Foram reservadas 4:
         *
         * 0, 1, 2, 3
         *
         * Começando em 0, o <= incluiu uma repetição a mais.
         *
         * Formas corretas:
         *
         * for (int vaga = 0; vaga < totalVagas; vaga++)
         *
         * ou:
         *
         * for (int vaga = 1; vaga <= totalVagas; vaga++)
         */


        // ✔ FORMA ADEQUADA PARA O CASO ANTERIOR

        for (int vaga = 1; vaga <= totalVagas; vaga++) {
            System.out.println("Forma adequada: vaga " + vaga + " reservada");
        }


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - SEM ATUALIZAÇÃO (LAÇO INFINITO)
        // -------------------------------------------------

        // for (int tentativa = 1; tentativa <= 3; ) {
        //     System.out.println("Tentativa " + tentativa);
        // }

        /*
         * O código acima está comentado de propósito.
         *
         * Se for executado, o programa NUNCA termina.
         *
         * A parte de atualização está vazia, então tentativa
         * continua valendo 1 e a condição 1 <= 3 é sempre true.
         */


        // -------------------------------------------------
        // ❌ EXEMPLOS QUE NÃO COMPILAM
        // -------------------------------------------------

        // for (int i = 1, i <= 5, i++) { }
        // → as partes do for são separadas por ponto e vírgula.

        // for (int i = 1; i <= 3; i++) { }
        // System.out.println(i);
        // → i só existe dentro do for: cannot find symbol.

        /*
         * As linhas acima estão comentadas de propósito.
         *
         * Se forem descomentadas, o programa NÃO compila.
         */


        // -------------------------------------------------
        // EXEMPLO 8 - CONTINUIDADE DO PROGRAMA
        // -------------------------------------------------

        for (int andar = 1; andar <= 3; andar++) {
            System.out.println("Vistoria do andar " + andar + " concluída");
        }

        System.out.println("Vistoria do prédio finalizada");

        /*
         * Quando a condição se torna false, o for termina e o
         * programa continua a partir da instrução seguinte.
         */
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Crie um programa que exiba a programação de uma semana de
     * treinos.
     *
     * O programa deve exibir:
     *
     * "Dia 1: treino concluído"
     * "Dia 2: treino concluído"
     * ...
     * "Dia 7: treino concluído"
     *
     *
     * Utilize:
     *
     * for
     *
     *
     * Antes de escrever o código, responda:
     *
     * 1 → Qual será a inicialização?
     *
     * 2 → Qual será a condição?
     *
     * 3 → Qual será a atualização?
     *
     * 4 → Se a inicialização fosse int dia = 0, como a condição
     *     precisaria mudar para continuar com 7 repetições?
     *
     *
     * DESAFIO:
     *
     * Crie um programa que exiba a contagem regressiva de um
     * lançamento a partir de 10, mostrando apenas os números pares:
     *
     * 10 8 6 4 2
     *
     * Depois exiba:
     *
     * "Lançamento!"
     *
     * Antes de executar, responda:
     *
     * - qual deve ser a atualização?
     *
     * - o que aconteceria se a condição fosse i != 1?
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * As três partes do for são opcionais.
     *
     * Esta linha compila:
     *
     * for (;;) {
     *     ...
     * }
     *
     * Sem condição, o Java considera que ela é sempre verdadeira, e
     * o laço é infinito, equivalente a while (true).
     *
     *
     * Outra curiosidade: o nome i para contadores vem de uma
     * convenção antiga da matemática e das primeiras linguagens de
     * programação, em que i, j e k eram usados como índices.
     *
     * Por isso, laços dentro de laços costumam usar i, j e k.
     *
     *
     * Existe também uma versão do for criada para percorrer
     * coleções de dados, chamada de for-each (for aprimorado).
     *
     * No roadmap, ela aparece no módulo de Collections Framework,
     * em Enhanced For Loop.
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * O for reúne as três partes de um laço controlado por contador
     * em uma única linha.
     *
     * Estrutura:
     *
     * for (inicializacao; condicao; atualizacao) {
     *     ...
     * }
     *
     *
     * Ordem de execução:
     *
     * - inicialização: uma única vez;
     *
     * - condição: antes de cada iteração;
     *
     * - bloco: quando a condição é true;
     *
     * - atualização: ao final de cada iteração.
     *
     *
     * i++ soma 1 e i-- subtrai 1.
     *
     * A variável declarada no for só existe dentro dele.
     *
     *
     * Cuidado com o OFF-BY-ONE:
     *
     * de 1 até N → i = 1; i <= N
     *
     * de 0 até N - 1 → i = 0; i < N
     *
     *
     * Escolhendo a estrutura:
     *
     * QUANTIDADE CONHECIDA              → for
     *
     * QUANTIDADE DESCONHECIDA           → while
     *
     * PRECISA EXECUTAR PELO MENOS UMA   → do while
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - The for Statement:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/for.html
     *
     * - Java Language Specification - The for Statement:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html#jls-14.14
     */
}
