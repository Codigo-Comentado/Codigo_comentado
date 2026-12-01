package a01_logica_de_programacao;

import java.util.Scanner;

/**
 * A21 - while
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A21
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Operadores Relacionais, Operadores Lógicos,
 *                 Entrada de Dados, if, Estruturas de Repetição
 * @proximos       do while
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A21_While {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * O while é uma estrutura de repetição que executa um bloco de
     * código ENQUANTO uma condição for verdadeira.
     *
     * A palavra "while" significa "enquanto".
     *
     * Exemplo:
     *
     * int contador = 1;
     *
     * while (contador <= 3) {
     *     System.out.println("Contador: " + contador);
     *     contador = contador + 1;
     * }
     *
     * Leitura:
     *
     * "Enquanto o contador for menor ou igual a 3, exiba o contador
     * e some 1 a ele."
     *
     * Resultado:
     *
     * Contador: 1
     * Contador: 2
     * Contador: 3
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * A estrutura básica é:
     *
     * while (condicao) {
     *
     *     // Executado enquanto a condição for true.
     *
     * }
     *
     *
     * O Java executa o while em etapas:
     *
     * 1. avalia a condição;
     *
     * 2. se ela for true, executa o bloco inteiro;
     *
     * 3. ao chegar no fim do bloco, VOLTA para a condição;
     *
     * 4. repete os passos 1 a 3;
     *
     * 5. quando a condição for false, pula o bloco e continua a
     *    execução após o while.
     *
     *
     * Assim como no if, a condição precisa resultar em um boolean:
     *
     * true ou false
     */


    /*
     * A CONDIÇÃO É TESTADA ANTES DE CADA ITERAÇÃO
     * -------------------------------------------------------------
     * Esta é a característica mais importante do while:
     *
     * A condição é verificada ANTES de executar o bloco, em TODAS
     * as iterações.
     *
     * Acompanhando o exemplo anterior:
     *
     * contador = 1 → 1 <= 3 → true  → executa o bloco
     * contador = 2 → 2 <= 3 → true  → executa o bloco
     * contador = 3 → 3 <= 3 → true  → executa o bloco
     * contador = 4 → 4 <= 3 → false → sai do while
     *
     *
     * Observe que a condição foi testada 4 vezes, mas o bloco foi
     * executado apenas 3.
     *
     * A última verificação é a que encerra o laço.
     */


    /*
     * E SE A CONDIÇÃO JÁ NASCER FALSA?
     * -------------------------------------------------------------
     * Como a condição é testada ANTES, o bloco pode não ser executado
     * nenhuma vez.
     *
     * Exemplo:
     *
     * int estoque = 0;
     *
     * while (estoque > 0) {
     *     System.out.println("Vendendo uma unidade");
     *     estoque = estoque - 1;
     * }
     *
     * Avaliação:
     *
     * 0 > 0 → false
     *
     * O bloco é ignorado e o programa segue normalmente.
     *
     *
     * Esse comportamento é desejado em muitas situações: se não
     * existe estoque, nenhuma venda deve acontecer.
     *
     * O while executa de ZERO a muitas vezes.
     */


    /*
     * FLUXO DE EXECUÇÃO
     * -------------------------------------------------------------
     *
     *                  +-----------------+
     *                  |                 |
     *                  v                 |
     *              condição?             |
     *              /       \             |
     *           true       false         |
     *            |           |           |
     *            v           |           |
     *     executa o bloco    |           |
     *            |           |           |
     *            +-----------|-----------+
     *                        |
     *                        v
     *              continua após o while
     *
     * O caminho do true sempre volta para a condição.
     *
     * Apenas o caminho do false sai do laço.
     */


    /*
     * REPETIÇÕES DE QUANTIDADE DESCONHECIDA
     * -------------------------------------------------------------
     * O while é especialmente útil quando NÃO sabemos, antes de
     * executar, quantas repetições serão necessárias.
     *
     * Exemplos:
     *
     * - ler valores até o usuário digitar 0;
     *
     * - pedir a senha até o usuário acertar;
     *
     * - pagar parcelas enquanto houver saldo;
     *
     * - processar pedidos enquanto a fila não estiver vazia.
     *
     *
     * Um padrão muito comum é o de VALOR SINALIZADOR (também chamado
     * de sentinela):
     *
     * um valor especial que, quando digitado, indica que a
     * repetição deve parar.
     *
     * Exemplo conceitual:
     *
     * ler um valor
     *
     * enquanto o valor for diferente de 0:
     *     processar o valor
     *     ler o próximo valor
     *
     * O 0 é o sinalizador de parada.
     *
     * Observe que a leitura acontece em dois lugares:
     *
     * - ANTES do while, para ter o primeiro valor a ser testado;
     *
     * - no FIM do bloco, para atualizar o valor testado na
     *   condição.
     *
     * A leitura no fim do bloco é a ATUALIZAÇÃO desse laço.
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Na aula anterior, vimos que estruturas de repetição evitam
     * escrever o mesmo código várias vezes.
     *
     * O while é a forma mais direta de representar a ideia:
     *
     * "repita ENQUANTO isso for verdade"
     *
     * Muitas regras do mundo real são descritas exatamente assim:
     *
     * - enquanto houver clientes na fila, atenda;
     *
     * - enquanto a senha estiver errada, peça novamente;
     *
     * - enquanto houver saldo, permita o saque.
     *
     * O while traduz essas regras para o código quase palavra por
     * palavra.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Utilize while quando:
     *
     * - a quantidade de repetições não é conhecida antes da
     *   execução;
     *
     * - a repetição depende de uma condição que pode mudar por
     *   vários motivos (valor digitado, saldo, estoque);
     *
     * - o bloco pode não precisar ser executado nenhuma vez;
     *
     * - a regra pode ser descrita como "enquanto ... faça ...".
     *
     *
     * É muito comum utilizar while para:
     *
     * - ler dados até um sinalizador de parada;
     * - validar entradas;
     * - consumir saldos e estoques;
     * - processar filas;
     * - repetir tentativas.
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     *
     * 1. QUANDO O BLOCO PRECISA EXECUTAR PELO MENOS UMA VEZ
     *
     * Por exemplo, exibir um menu antes de perguntar a opção.
     *
     * Nesse caso, o do while (próxima aula) costuma ser mais
     * adequado.
     *
     *
     * 2. QUANDO A QUANTIDADE DE REPETIÇÕES É CONHECIDA
     *
     * Contar de 1 a 10, repetir 12 parcelas ou percorrer uma
     * quantidade fixa de itens são situações em que o for deixa
     * início, condição e atualização reunidos em uma única linha.
     *
     * O while funciona, mas o for costuma ser mais claro.
     *
     *
     * 3. QUANDO NÃO EXISTE UMA CONDIÇÃO DE PARADA CLARA
     *
     * Se não é possível explicar quando o laço termina, a lógica
     * precisa ser revista antes de escrever o while.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Estrutura simples e fácil de ler.
     * - Ideal para repetições de quantidade desconhecida.
     * - Não executa o bloco quando a condição já começa falsa.
     * - Representa diretamente regras do tipo "enquanto".
     * - Funciona com qualquer condição booleana.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - A atualização da condição fica dentro do bloco e pode ser
     *   esquecida.
     * - Esquecer a atualização gera um laço infinito.
     * - Para contagens simples, o for costuma ser mais organizado.
     * - Em leituras com sinalizador, exige ler o valor antes e
     *   dentro do laço.
     */


    /*
     * CHAVES E PONTO E VÍRGULA
     * -------------------------------------------------------------
     * Assim como no if, o while sem chaves repete apenas a PRIMEIRA
     * instrução seguinte.
     *
     * while (contador <= 3)
     *     System.out.println(contador);
     *     contador = contador + 1;
     *
     * Apesar da indentação, apenas o println faz parte do laço.
     *
     * A atualização fica de fora e o laço se torna infinito.
     *
     *
     * Outro erro perigoso é o ponto e vírgula logo após a condição:
     *
     * while (contador <= 3); {
     *     ...
     * }
     *
     * O ; encerra o while ali mesmo, com um bloco vazio.
     *
     * Se a condição for true, o programa fica preso nesse laço
     * vazio para sempre.
     *
     * Por isso: sempre utilize chaves e nunca coloque ; depois do
     * while (condicao).
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. SEMPRE UTILIZE CHAVES
     *
     * Mesmo que o bloco tenha uma única instrução.
     *
     *
     * 2. GARANTA A ATUALIZAÇÃO DA CONDIÇÃO
     *
     * Antes de executar, aponte qual linha do bloco faz a condição
     * se aproximar de false.
     *
     *
     * 3. ESCREVA CONDIÇÕES CLARAS
     *
     * Prefira:
     *
     * while (saldo >= valorParcela)
     *
     * a condições confusas com várias negações.
     *
     * Condições longas podem ser guardadas em uma variável boolean
     * com nome claro.
     *
     *
     * 4. NO PADRÃO SINALIZADOR, LEIA ANTES E NO FIM DO BLOCO
     *
     * Assim o primeiro valor é testado antes de ser processado, e o
     * sinalizador nunca é processado como se fosse um dado válido.
     *
     *
     * 5. INFORME O SINALIZADOR AO USUÁRIO
     *
     * Exiba mensagens como:
     *
     * "Digite o valor (0 para encerrar): "
     *
     * O usuário precisa saber como parar.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. ESQUECER DE ATUALIZAR A VARIÁVEL DE CONTROLE
     *
     * Exemplo:
     *
     * int senhaTentativas = 1;
     *
     * while (senhaTentativas <= 3) {
     *     System.out.println("Tentativa " + senhaTentativas);
     * }
     *
     * senhaTentativas nunca muda.
     *
     * 1 <= 3 → true, para sempre.
     *
     * O programa entra em LAÇO INFINITO.
     *
     * O código compila.
     *
     * O problema é de LÓGICA.
     */


    /*
     * 2. ATUALIZAR A VARIÁVEL FORA DO BLOCO
     * -------------------------------------------------------------
     * Exemplo:
     *
     * while (contador <= 3) {
     *     System.out.println(contador);
     * }
     * contador = contador + 1;
     *
     * A atualização está DEPOIS do while.
     *
     * Ela só seria executada quando o laço terminasse, mas o laço
     * nunca termina, porque depende dela.
     */


    /*
     * 3. COLOCAR PONTO E VÍRGULA APÓS A CONDIÇÃO
     * -------------------------------------------------------------
     * Exemplo:
     *
     * while (contador <= 3); {
     *     System.out.println(contador);
     *     contador = contador + 1;
     * }
     *
     * O ; cria um while com bloco vazio.
     *
     * As chaves seguintes passam a ser um bloco comum, que NÃO faz
     * parte do laço.
     *
     * Se contador <= 3 for true, o programa trava no laço vazio.
     */


    /*
     * 4. PROCESSAR O SINALIZADOR COMO SE FOSSE UM DADO
     * -------------------------------------------------------------
     * Exemplo de ordem incorreta:
     *
     * while (valor != 0) {
     *     valor = scanner.nextInt();
     *     soma = soma + valor;
     * }
     *
     * Aqui, a leitura acontece ANTES do processamento dentro do
     * bloco.
     *
     * Quando o usuário digita 0, esse 0 é somado antes de o while
     * testar a condição novamente.
     *
     * Com uma soma, o 0 não altera o resultado. Mas se o laço
     * estivesse CONTANDO os valores, o sinalizador seria contado
     * como se fosse um valor válido.
     *
     * A ordem correta é:
     *
     * ler o primeiro valor ANTES do while;
     *
     * dentro do bloco: processar e, no fim, ler o próximo.
     */


    /*
     * 5. CONDIÇÃO QUE NUNCA PODE SE TORNAR FALSA
     * -------------------------------------------------------------
     * Exemplo:
     *
     * int numero = 1;
     *
     * while (numero != 10) {
     *     numero = numero + 2;
     * }
     *
     * numero assume os valores:
     *
     * 1, 3, 5, 7, 9, 11, 13...
     *
     * Ele nunca será exatamente 10.
     *
     * A condição numero != 10 continua true e o laço é infinito.
     *
     * Em contagens, prefira condições com <, <=, > ou >=:
     *
     * while (numero < 10)
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine um frentista abastecendo um carro.
     *
     * Antes de cada litro, ele olha para o tanque e pergunta:
     *
     * "O tanque ainda NÃO está cheio?"
     *
     * Se a resposta for sim, ele coloca mais um litro e pergunta de
     * novo.
     *
     * Quando o tanque enche, ele para.
     *
     *
     * E se o carro já chegar com o tanque cheio?
     *
     * Na primeira verificação a resposta já é não, e nenhum litro é
     * colocado.
     *
     *
     * O while funciona da mesma forma:
     *
     * - a pergunta é a condição;
     *
     * - cada litro é uma iteração;
     *
     * - o tanque enchendo é a atualização que aproxima o fim;
     *
     * - a pergunta acontece ANTES de cada litro, inclusive do
     *   primeiro.
     *
     *
     * E o laço infinito?
     *
     * É uma mangueira desconectada: o frentista continua
     * abastecendo, mas o tanque nunca enche.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - CONTAGEM SIMPLES
        // -------------------------------------------------

        int contador = 1;

        while (contador <= 5) {
            System.out.println("Contador: " + contador);
            contador = contador + 1;
        }

        /*
         * contador = 1 → 1 <= 5 → true  → exibe 1
         * ...
         * contador = 5 → 5 <= 5 → true  → exibe 5
         * contador = 6 → 6 <= 5 → false → sai do while
         */


        // -------------------------------------------------
        // EXEMPLO 2 - CONTAGEM REGRESSIVA
        // -------------------------------------------------

        int segundosRestantes = 3;

        while (segundosRestantes > 0) {
            System.out.println("Decolagem em " + segundosRestantes + "...");
            segundosRestantes = segundosRestantes - 1;
        }

        System.out.println("Decolagem!");

        /*
         * Aqui a variável DIMINUI a cada iteração.
         *
         * 3 → 2 → 1 → 0
         *
         * Com 0, a condição 0 > 0 é false e o laço termina.
         */


        // -------------------------------------------------
        // EXEMPLO 3 - CONDIÇÃO QUE JÁ NASCE FALSA
        // -------------------------------------------------

        int unidadesEmEstoque = 0;

        while (unidadesEmEstoque > 0) {
            System.out.println("Vendendo uma unidade");
            unidadesEmEstoque = unidadesEmEstoque - 1;
        }

        System.out.println(
                "Unidades em estoque: " + unidadesEmEstoque
                        + ". Nenhuma venda realizada."
        );

        /*
         * 0 > 0 → false já na primeira verificação.
         *
         * O bloco não foi executado nenhuma vez.
         */


        // -------------------------------------------------
        // EXEMPLO 4 - REPETIÇÃO QUE DEPENDE DE UM SALDO
        // -------------------------------------------------

        double saldoDisponivel = 1000.0;
        double valorParcela = 275.0;
        int parcelasPagas = 0;

        while (saldoDisponivel >= valorParcela) {
            saldoDisponivel = saldoDisponivel - valorParcela;
            parcelasPagas = parcelasPagas + 1;
            System.out.println(
                    "Parcela " + parcelasPagas + " paga. Saldo: R$ "
                            + saldoDisponivel
            );
        }

        System.out.println("Parcelas pagas com o saldo: " + parcelasPagas);

        /*
         * Não informamos quantas parcelas seriam pagas.
         *
         * O laço continua enquanto houver saldo para mais uma
         * parcela:
         *
         * 1000 → 725 → 450 → 175
         *
         * Com 175, a condição 175 >= 275 é false.
         *
         * Resultado: 3 parcelas.
         */


        // -------------------------------------------------
        // EXEMPLO 5 - SOMANDO ATÉ ATINGIR UMA META
        // -------------------------------------------------

        double metaEconomia = 500.0;
        double depositoMensal = 120.0;
        double totalGuardado = 0.0;
        int mesesNecessarios = 0;

        while (totalGuardado < metaEconomia) {
            totalGuardado = totalGuardado + depositoMensal;
            mesesNecessarios = mesesNecessarios + 1;
        }

        System.out.println(
                "Meta atingida em " + mesesNecessarios + " meses. Total: R$ "
                        + totalGuardado
        );

        /*
         * 0 → 120 → 240 → 360 → 480 → 600
         *
         * Com 600, a condição 600 < 500 é false.
         *
         * Resultado: 5 meses.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - CONDIÇÃO DE PARADA CLARA
        // -------------------------------------------------

        int pedidosNaFila = 3;

        while (pedidosNaFila > 0) {
            System.out.println(
                    "Exemplo correto: processando pedido. Restam "
                            + pedidosNaFila
            );
            pedidosNaFila = pedidosNaFila - 1;
        }

        System.out.println("Exemplo correto: fila de pedidos vazia");

        /*
         * CONDIÇÃO    → pedidosNaFila > 0
         *
         * ATUALIZAÇÃO → pedidosNaFila = pedidosNaFila - 1
         *
         * Cada iteração diminui a fila, até a condição se tornar
         * false.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - SEM ATUALIZAÇÃO (LAÇO INFINITO)
        // -------------------------------------------------

        // int pedidosPendentes = 3;
        //
        // while (pedidosPendentes > 0) {
        //     System.out.println(
        //             "Processando pedido. Restam " + pedidosPendentes
        //     );
        // }

        /*
         * O código acima está comentado de propósito.
         *
         * Se for executado, o programa NUNCA termina.
         *
         * Por quê?
         *
         * pedidosPendentes começa em 3 e nenhuma instrução dentro do
         * bloco altera esse valor.
         *
         * A condição é sempre:
         *
         * 3 > 0 → true
         *
         * O programa exibe "Processando pedido. Restam 3" sem parar.
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador.
         *
         * O erro está na lógica: faltou a atualização da variável de
         * controle dentro do bloco:
         *
         * pedidosPendentes = pedidosPendentes - 1;
         *
         * Se executar um laço infinito por engano, interrompa o
         * programa pela IDE ou com Ctrl + C no terminal.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - CONDIÇÃO QUE NUNCA SE TORNA FALSA
        // -------------------------------------------------

        // int numeroImpar = 1;
        //
        // while (numeroImpar != 10) {
        //     System.out.println(numeroImpar);
        //     numeroImpar = numeroImpar + 2;
        // }

        /*
         * Também comentado de propósito.
         *
         * A variável é atualizada, mas assume apenas valores
         * ímpares:
         *
         * 1, 3, 5, 7, 9, 11...
         *
         * Ela "pula" o 10 e a condição numeroImpar != 10 nunca se
         * torna false.
         */


        // ✔ FORMA ADEQUADA PARA O CASO ANTERIOR

        int numeroImpar = 1;

        while (numeroImpar < 10) {
            System.out.println("Número ímpar: " + numeroImpar);
            numeroImpar = numeroImpar + 2;
        }

        /*
         * Com <, qualquer valor a partir de 10 encerra o laço:
         *
         * 1, 3, 5, 7, 9 → exibidos
         *
         * 11 < 10 → false → fim do laço
         */


        // -------------------------------------------------
        // EXEMPLO 6 - LEITURA ATÉ UM SINALIZADOR DE PARADA
        // -------------------------------------------------

        Scanner scanner = new Scanner(System.in);

        int totalUnidades = 0;
        int quantidadeLancamentos = 0;

        System.out.print(
                "Digite a quantidade de unidades vendidas (0 para"
                        + " encerrar): "
        );
        int unidadesVendidas = scanner.nextInt();

        while (unidadesVendidas != 0) {
            totalUnidades = totalUnidades + unidadesVendidas;
            quantidadeLancamentos = quantidadeLancamentos + 1;

            System.out.print(
                    "Digite a quantidade de unidades vendidas (0"
                            + " para encerrar): "
            );
            unidadesVendidas = scanner.nextInt();
        }

        System.out.println("Lançamentos registrados: " + quantidadeLancamentos);
        System.out.println("Total de unidades vendidas: " + totalUnidades);

        /*
         * Não sabemos quantos lançamentos o usuário vai registrar.
         *
         * O 0 é o SINALIZADOR DE PARADA.
         *
         * Observe as duas leituras:
         *
         * - ANTES do while: obtém o primeiro valor a ser testado.
         *
         *   Se o usuário digitar 0 logo de início, o bloco não é
         *   executado nenhuma vez.
         *
         * - no FIM do bloco: obtém o próximo valor.
         *
         *   Essa leitura é a ATUALIZAÇÃO do laço.
         *
         * Como o 0 é testado antes de ser processado, ele nunca é
         * contado como um lançamento.
         *
         * Exemplo de execução:
         *
         * 12 → 5 → 8 → 0
         *
         * Lançamentos registrados: 3
         * Total de unidades vendidas: 25
         */


        // -------------------------------------------------
        // EXEMPLO 7 - CONTINUIDADE DO PROGRAMA
        // -------------------------------------------------

        int volumesCarregados = 0;
        int capacidadeVeiculo = 4;

        while (volumesCarregados < capacidadeVeiculo) {
            volumesCarregados = volumesCarregados + 1;
            System.out.println("Volume " + volumesCarregados + " carregado");
        }

        System.out.println("Veículo carregado. Iniciando entrega.");

        /*
         * Quando a condição se torna false, o programa continua a
         * partir da instrução seguinte ao while.
         */

        scanner.close();
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Crie um programa que calcule a média de notas digitadas pelo
     * usuário.
     *
     * Regras:
     *
     * - o usuário digita uma nota por vez;
     *
     * - o valor -1 encerra a digitação;
     *
     * - ao final, exiba a quantidade de notas e a média.
     *
     *
     * Utilize:
     *
     * Scanner
     * while
     * um acumulador para a soma
     * um contador para a quantidade
     *
     *
     * Antes de escrever o código, responda:
     *
     * 1 → Qual é o sinalizador de parada?
     *
     * 2 → Onde deve acontecer a primeira leitura?
     *
     * 3 → Qual instrução atualiza a condição do while?
     *
     * 4 → O que acontece se o usuário digitar -1 logo de início?
     *     Como evitar uma divisão por zero nesse caso?
     *
     * Dica: dependendo da configuração regional do computador, o
     * nextDouble() pode esperar a vírgula como separador decimal
     * (7,5 em vez de 7.5).
     *
     *
     * DESAFIO:
     *
     * Crie um programa de tentativa de senha.
     *
     * Utilize:
     *
     * String senhaCorreta = "java2026";
     *
     * O programa deve pedir a senha ENQUANTO ela estiver errada E o
     * usuário ainda tiver tentativas (máximo de 3).
     *
     * Ao final, exiba:
     *
     * "Acesso liberado"
     *
     * ou:
     *
     * "Acesso bloqueado"
     *
     * Dica: para comparar textos, utilize:
     *
     * senhaDigitada.equals(senhaCorreta)
     *
     * Comparar Strings com == não é adequado, assunto que será
     * aprofundado no Módulo 2.
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * É possível escrever um while intencionalmente infinito:
     *
     * while (true) {
     *     ...
     * }
     *
     * Ele é usado em programas que devem rodar continuamente, como
     * servidores.
     *
     * Nesses casos, a saída do laço acontece por outros meios, como
     * a instrução break, estudada mais adiante no roadmap.
     *
     *
     * Outra curiosidade: o compilador do Java consegue identificar
     * alguns laços impossíveis.
     *
     * while (false) {
     *     System.out.println("Nunca executa");
     * }
     *
     * Esse código gera ERRO DE COMPILAÇÃO (unreachable statement),
     * porque o compilador percebe que a instrução dentro do bloco
     * nunca poderá ser alcançada.
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * O while repete um bloco de código ENQUANTO a condição for
     * verdadeira.
     *
     * Estrutura:
     *
     * while (condicao) {
     *     ...
     * }
     *
     *
     * O Java:
     *
     * - testa a condição ANTES de cada iteração;
     *
     * - executa o bloco quando ela é true;
     *
     * - volta para a condição ao final do bloco;
     *
     * - sai do laço quando ela é false.
     *
     *
     * Se a condição já começar falsa, o bloco não é executado
     * nenhuma vez.
     *
     *
     * Todo while precisa de uma ATUALIZAÇÃO dentro do bloco que
     * aproxime a condição de false.
     *
     * Sem ela, o laço se torna INFINITO.
     *
     *
     * O while é ideal quando a quantidade de repetições não é
     * conhecida antes da execução, como na leitura de valores até
     * um SINALIZADOR DE PARADA.
     *
     *
     * Portanto:
     *
     * ENQUANTO A CONDIÇÃO FOR VERDADEIRA, O BLOCO SE REPETE.
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - The while and do-while Statements:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/while.html
     *
     * - Java Language Specification - The while Statement:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html#jls-14.12
     */
}
