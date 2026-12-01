package a01_logica_de_programacao;
/**
 * A25 - continue
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A25
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Estruturas de Repetição, while, do while, for,
 *                 break
 * @proximos       Escopo de Variáveis
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A25_Continue {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * O continue é uma palavra-chave que PULA o restante da
     * iteração atual e passa para a PRÓXIMA iteração do laço.
     *
     * Diferente do break, ele NÃO encerra o laço.
     *
     * Ele apenas diz:
     *
     * "Ignore o resto deste bloco nesta volta e siga para a
     * próxima."
     *
     *
     * Exemplo:
     *
     * for (int numero = 1; numero <= 5; numero++) {
     *
     *     if (numero == 3) {
     *         continue;
     *     }
     *
     *     System.out.println(numero);
     * }
     *
     * Resultado:
     *
     * 1
     * 2
     * 4
     * 5
     *
     * Quando numero vale 3, o continue pula o println.
     *
     * O laço segue normalmente com o 4 e o 5.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * A estrutura mais comum é:
     *
     * laço (condicao) {
     *
     *     if (condicaoParaPular) {
     *         continue;
     *     }
     *
     *     // Instruções executadas apenas quando NÃO pulamos.
     * }
     *
     *
     * Assim como o break, o continue quase sempre aparece dentro
     * de um if.
     *
     *
     * Quando o Java encontra um continue:
     *
     * 1. ignora as instruções abaixo dele naquela iteração;
     *
     * 2. no for, executa a ATUALIZAÇÃO (ex: i++);
     *
     * 3. testa a CONDIÇÃO do laço novamente;
     *
     * 4. se ela for true, começa a próxima iteração.
     *
     *
     * No while e no do while, não existe uma parte de atualização
     * separada: o continue vai direto para o teste da condição.
     */


    /*
     * BREAK E CONTINUE
     * -------------------------------------------------------------
     * Os dois interrompem a iteração atual, mas com resultados
     * completamente diferentes:
     *
     *
     * break
     *
     * → ENCERRA o laço.
     *
     * → nenhuma outra iteração acontece.
     *
     * → "Pare de procurar."
     *
     *
     * continue
     *
     * → PULA apenas a iteração atual.
     *
     * → o laço continua com as próximas.
     *
     * → "Pule este item e siga para o próximo."
     *
     *
     * Comparando com o mesmo laço:
     *
     * for (int i = 1; i <= 5; i++) {
     *     if (i == 3) {
     *         break;      ou      continue;
     *     }
     *     System.out.println(i);
     * }
     *
     * Com break    → 1, 2
     *
     * Com continue → 1, 2, 4, 5
     */


    /*
     * FLUXO DE EXECUÇÃO
     * -------------------------------------------------------------
     *
     *          +----------> condição do laço?
     *          |             /          \
     *          |          true          false
     *          |           |              |
     *          |           v              v
     *          |   condição do continue?  fim do laço
     *          |     /          \
     *          |  false         true
     *          |    |             |
     *          |    v             |
     *          |  resto do        |
     *          |  bloco           |
     *          |    |             |
     *          +----+-------------+
     *       (no for, passando pela atualização)
     *
     * Observe que o caminho do continue VOLTA para a condição.
     *
     * Já o break, visto na aula anterior, SAI do laço.
     */


    /*
     * ONDE O CONTINUE PODE SER USADO?
     * -------------------------------------------------------------
     * O continue pode ser usado apenas dentro de laços:
     *
     * - for;
     * - while;
     * - do while.
     *
     *
     * Diferente do break, ele NÃO pode ser usado para encerrar um
     * case de switch.
     *
     * Exemplo que não compila (quando o switch não está dentro de
     * um laço):
     *
     * switch (opcao) {
     *     case 1:
     *         continue;
     * }
     *
     * O compilador apresenta um erro semelhante a:
     *
     * continue outside of loop
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Muitos laços percorrem vários itens, mas apenas alguns
     * precisam ser processados.
     *
     * Por exemplo:
     *
     * - somar apenas os valores positivos;
     *
     * - enviar e-mails apenas para clientes ativos;
     *
     * - processar pedidos, ignorando os cancelados;
     *
     * - exibir apenas os números pares.
     *
     *
     * Sem o continue, todo o processamento ficaria dentro de um if:
     *
     * for (...) {
     *     if (itemValido) {
     *         // muitas instruções
     *     }
     * }
     *
     * Com o continue, os itens que devem ser ignorados são
     * descartados logo no início, e o restante do bloco trata
     * apenas dos itens válidos:
     *
     * for (...) {
     *     if (!itemValido) {
     *         continue;
     *     }
     *
     *     // muitas instruções
     * }
     *
     * Esse estilo é conhecido como CLÁUSULA DE GUARDA: as
     * situações que não interessam são tratadas primeiro.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Utilize continue quando:
     *
     * - alguns itens devem ser IGNORADOS, mas o laço deve
     *   continuar com os demais;
     *
     * - o motivo para ignorar o item é simples e pode ser
     *   verificado no início do bloco;
     *
     * - evitar o continue exigiria colocar todo o bloco dentro de
     *   um if.
     *
     *
     * É muito comum utilizar continue para:
     *
     * - filtrar valores inválidos;
     * - ignorar registros cancelados ou inativos;
     * - pular itens já processados;
     * - processar apenas valores de uma faixa.
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     *
     * 1. QUANDO UM IF SIMPLES É MAIS CLARO
     *
     * Para uma ou duas instruções, um if comum costuma ser mais
     * fácil de ler:
     *
     * if (numero % 2 == 0) {
     *     System.out.println(numero);
     * }
     *
     *
     * 2. QUANDO O OBJETIVO É PARAR O LAÇO
     *
     * Se nenhum item depois daquele precisa ser processado, o
     * correto é break.
     *
     *
     * 3. NO MEIO OU NO FIM DE BLOCOS LONGOS
     *
     * Um continue escondido no meio de muitas instruções faz o
     * leitor achar que todas as linhas são executadas em todas as
     * iterações.
     *
     *
     * 4. EM WHILE, ANTES DA ATUALIZAÇÃO
     *
     * Como veremos nos erros comuns, isso pode criar um laço
     * infinito.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Permite ignorar itens sem interromper o laço.
     * - Evita blocos inteiros dentro de um if.
     * - Deixa claro, no início do bloco, quais itens são
     *   descartados.
     * - Facilita filtros simples.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - Pode ser confundido com break.
     * - Vários continues no mesmo laço dificultam a leitura.
     * - No while, pode pular a atualização e gerar laço infinito.
     * - Não pode ser usado fora de laços.
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. USE CONTINUE NO INÍCIO DO BLOCO
     *
     * Descarte os itens indesejados logo no começo.
     *
     *
     * 2. DEIXE CLARO O MOTIVO DO CONTINUE
     *
     * A condição do if deve explicar por que o item está sendo
     * ignorado:
     *
     * if (pedidoCancelado) {
     *     continue;
     * }
     *
     *
     * 3. NO WHILE, ATUALIZE A VARIÁVEL ANTES DO CONTINUE
     *
     * Garanta que a condição do laço continue avançando, mesmo nas
     * iterações puladas.
     *
     *
     * 4. ANTES DE ESCREVER, PERGUNTE: PULAR OU PARAR?
     *
     * "Os próximos itens ainda precisam ser analisados?"
     *
     * Sim → continue
     *
     * Não → break
     *
     *
     * 5. PREFIRA UM ÚNICO CONTINUE POR LAÇO
     *
     * Se existirem vários motivos para pular, eles podem ser
     * reunidos em uma única condição.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. CONFUNDIR CONTINUE COM BREAK
     *
     * Objetivo: somar apenas os valores positivos de uma sequência.
     *
     * Valores: 50, -20, 30, -10, 40
     *
     * Com break:
     *
     * if (valor < 0) {
     *     break;
     * }
     * soma = soma + valor;
     *
     * Resultado: 50
     *
     * O laço PAROU no primeiro valor negativo e os valores 30 e 40
     * nunca foram somados.
     *
     * Com continue:
     *
     * if (valor < 0) {
     *     continue;
     * }
     * soma = soma + valor;
     *
     * Resultado: 120
     *
     * O código compila nos dois casos.
     *
     * O problema é de LÓGICA: a palavra-chave errada muda
     * completamente o resultado.
     */


    /*
     * 2. CONTINUE ANTES DA ATUALIZAÇÃO NO WHILE
     * -------------------------------------------------------------
     * Exemplo:
     *
     * int numero = 1;
     *
     * while (numero <= 5) {
     *     if (numero == 3) {
     *         continue;
     *     }
     *     System.out.println(numero);
     *     numero++;
     * }
     *
     * Quando numero vale 3, o continue volta para a condição SEM
     * passar pelo numero++.
     *
     * numero continua 3 para sempre.
     *
     * Resultado: LAÇO INFINITO.
     *
     * No for, isso não acontece, porque o continue passa pela
     * atualização (i++) antes de testar a condição.
     */


    /*
     * 3. USAR CONTINUE FORA DE UM LAÇO
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * if (saldo < 0) {
     *     continue;
     * }
     *
     * Resultado:
     *
     * continue outside of loop
     */


    /*
     * 4. COLOCAR O CONTINUE DEPOIS DO PROCESSAMENTO
     * -------------------------------------------------------------
     * Exemplo:
     *
     * for (int i = 1; i <= 5; i++) {
     *     System.out.println(i);
     *
     *     if (i == 3) {
     *         continue;
     *     }
     * }
     *
     * O continue está no FIM do bloco, depois do println.
     *
     * Quando i vale 3, o número já foi exibido.
     *
     * O continue não tem nenhum efeito: não existe mais nada para
     * pular.
     *
     * Para ignorar o 3, o continue deve vir ANTES do println.
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine uma playlist de músicas tocando no modo aleatório.
     *
     * Quando começa uma música de que você não gosta, você aperta
     * o botão PULAR.
     *
     * A playlist não para: ela segue para a próxima música.
     *
     *
     * Esse botão é o continue:
     *
     * - cada música é uma iteração;
     *
     * - "não gosto desta música" é a condição do continue;
     *
     * - apertar PULAR é o continue;
     *
     * - a playlist seguindo é o laço continuando.
     *
     *
     * Já o botão PARAR é o break: a playlist inteira é encerrada.
     *
     * Apertar PARAR quando queria PULAR é exatamente o erro de
     * confundir break com continue.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - PULANDO UM VALOR
        // -------------------------------------------------

        for (int numero = 1; numero <= 5; numero++) {

            if (numero == 3) {
                continue;
            }

            System.out.println("Número: " + numero);
        }

        /*
         * numero = 3 → continue → o println é pulado
         *
         * O laço segue com 4 e 5.
         *
         * Resultado: 1, 2, 4, 5
         */


        // -------------------------------------------------
        // EXEMPLO 2 - EXIBINDO APENAS OS NÚMEROS PARES
        // -------------------------------------------------

        for (int numero = 1; numero <= 10; numero++) {

            if (numero % 2 != 0) {
                continue;
            }

            System.out.print(numero + " ");
        }

        System.out.println();

        /*
         * Os números ímpares são pulados.
         *
         * Resultado: 2 4 6 8 10
         */


        // -------------------------------------------------
        // EXEMPLO 3 - IGNORANDO PEDIDOS CANCELADOS
        // -------------------------------------------------

        int pedidosProcessados = 0;

        for (int numeroPedido = 1; numeroPedido <= 8; numeroPedido++) {

            boolean pedidoCancelado =
                    numeroPedido == 2 || numeroPedido == 5 || numeroPedido == 6;

            if (pedidoCancelado) {
                System.out.println(
                        "Pedido " + numeroPedido + " cancelado. Ignorando."
                );
                continue;
            }

            System.out.println(
                    "Pedido " + numeroPedido + " enviado para separação"
            );
            pedidosProcessados++;
        }

        System.out.println("Pedidos processados: " + pedidosProcessados);

        /*
         * Os pedidos 2, 5 e 6 estão cancelados.
         *
         * O continue descarta esses pedidos logo no início do bloco
         * (cláusula de guarda), e o restante do bloco trata apenas
         * dos pedidos válidos.
         *
         * Resultado: 5 pedidos processados.
         */


        // -------------------------------------------------
        // EXEMPLO 4 - CONTINUE EM UM WHILE
        // -------------------------------------------------

        int dia = 0;

        while (dia < 7) {
            dia++;

            boolean fimDeSemana = dia == 1 || dia == 7;

            if (fimDeSemana) {
                continue;
            }

            System.out.println("Dia " + dia + ": relatório diário gerado");
        }

        /*
         * Observe que a atualização (dia++) acontece no INÍCIO do
         * bloco, antes do continue.
         *
         * Assim, mesmo nos dias pulados, a variável avança e o laço
         * termina normalmente.
         *
         * Os dias 1 e 7 (domingo e sábado) são pulados.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - SOMANDO APENAS OS POSITIVOS
        // -------------------------------------------------

        int somaPositivos = 0;

        for (int posicao = 1; posicao <= 5; posicao++) {

            int valorMovimentacao = 0;

            if (posicao == 1) {
                valorMovimentacao = 50;
            } else if (posicao == 2) {
                valorMovimentacao = -20;
            } else if (posicao == 3) {
                valorMovimentacao = 30;
            } else if (posicao == 4) {
                valorMovimentacao = -10;
            } else {
                valorMovimentacao = 40;
            }

            if (valorMovimentacao < 0) {
                continue;
            }

            somaPositivos = somaPositivos + valorMovimentacao;
        }

        System.out.println(
                "Exemplo correto (continue): soma dos positivos = "
                        + somaPositivos
        );

        /*
         * Valores: 50, -20, 30, -10, 40
         *
         * O continue pula os negativos, mas o laço segue até o fim.
         *
         * 50 + 30 + 40 = 120
         *
         * Os valores foram definidos por posição com else if porque
         * ainda não estudamos vetores, que permitem guardar uma
         * sequência de valores em uma única variável.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - BREAK NO LUGAR DE CONTINUE
        // -------------------------------------------------

        int somaComBreak = 0;

        for (int posicao = 1; posicao <= 5; posicao++) {

            int valorMovimentacao = 0;

            if (posicao == 1) {
                valorMovimentacao = 50;
            } else if (posicao == 2) {
                valorMovimentacao = -20;
            } else if (posicao == 3) {
                valorMovimentacao = 30;
            } else if (posicao == 4) {
                valorMovimentacao = -10;
            } else {
                valorMovimentacao = 40;
            }

            if (valorMovimentacao < 0) {
                break;
            }

            somaComBreak = somaComBreak + valorMovimentacao;
        }

        System.out.println(
                "Exemplo incorreto (break): soma dos positivos = "
                        + somaComBreak
        );

        /*
         * O resultado será:
         *
         * 50
         *
         * e não 120.
         *
         * Por quê?
         *
         * No primeiro valor negativo (-20), o break ENCERROU o laço.
         *
         * Os valores 30 e 40, que também deveriam ser somados, nunca
         * foram analisados.
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador.
         *
         * O erro está na escolha da palavra-chave: o objetivo era
         * PULAR os negativos, e não PARAR no primeiro deles.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - CONTINUE NO LUGAR DE BREAK
        // -------------------------------------------------

        int codigoProcurado = 3;
        int verificacoes = 0;

        for (int codigo = 1; codigo <= 6; codigo++) {
            verificacoes++;

            if (codigo == codigoProcurado) {
                System.out.println(
                        "Exemplo incorreto: código " + codigo + " encontrado"
                );
                continue;
            }
        }

        System.out.println(
                "Exemplo incorreto: verificações realizadas = " + verificacoes
        );

        /*
         * O código foi encontrado na 3ª verificação.
         *
         * Porém, o laço continuou até o fim:
         *
         * 6 verificações.
         *
         * O continue apenas pulou o resto daquela iteração (que nem
         * existia) e seguiu procurando.
         *
         * Em uma busca, depois de encontrar o item, o correto é break.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - CONTINUE ANTES DA ATUALIZAÇÃO
        // -------------------------------------------------

        // int contador = 1;
        //
        // while (contador <= 5) {
        //     if (contador == 3) {
        //         continue;
        //     }
        //     System.out.println(contador);
        //     contador++;
        // }

        /*
         * O código acima está comentado de propósito.
         *
         * Se for executado, o programa NUNCA termina.
         *
         * Quando contador vale 3, o continue volta para a condição
         * sem passar pelo contador++.
         *
         * contador fica preso no 3:
         *
         * 3 <= 5 → true → continue → 3 <= 5 → true → continue...
         *
         * Correção: atualizar a variável ANTES do continue, como no
         * Exemplo 4, ou usar um for.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO QUE NÃO COMPILA
        // -------------------------------------------------

        // if (somaPositivos > 100) { continue; }
        // → "continue outside of loop": continue só funciona dentro de laços.

        /*
         * A linha acima está comentada de propósito.
         *
         * Se for descomentada, o programa NÃO compila.
         */


        // -------------------------------------------------
        // EXEMPLO 5 - CONTINUIDADE DO PROGRAMA
        // -------------------------------------------------

        for (int assento = 1; assento <= 6; assento++) {

            boolean assentoOcupado = assento == 2 || assento == 4;

            if (assentoOcupado) {
                continue;
            }

            System.out.println("Assento " + assento + " disponível");
        }

        System.out.println("Mapa de assentos atualizado");

        /*
         * O continue pula apenas iterações.
         *
         * O laço termina normalmente pela sua condição e o programa
         * continua após ele.
         */
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Uma academia possui alunos com matrículas de 1 a 12.
     *
     * Os alunos com matrícula múltipla de 4 estão com a mensalidade
     * atrasada.
     *
     * Crie um programa que:
     *
     * - percorra as matrículas de 1 a 12;
     *
     * - pule os alunos com mensalidade atrasada;
     *
     * - exiba "Aluno X: acesso liberado" para os demais.
     *
     *
     * Utilize:
     *
     * for
     * if
     * continue
     *
     *
     * Antes de escrever o código, responda:
     *
     * 1 → Quais matrículas serão puladas?
     *
     * 2 → Quantos alunos terão acesso liberado?
     *
     * 3 → O que aconteceria se você usasse break no lugar de
     *     continue?
     *
     *
     * DESAFIO:
     *
     * Faça o mesmo exercício usando while.
     *
     * Antes de executar, responda:
     *
     * - onde deve ficar a atualização da matrícula para não gerar um
     *   laço infinito?
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * Assim como o break, o continue também aceita um RÓTULO para
     * pular para a próxima iteração de um laço externo:
     *
     * externo:
     * for (int i = 1; i <= 3; i++) {
     *     for (int j = 1; j <= 3; j++) {
     *         if (j == 2) {
     *             continue externo;
     *         }
     *     }
     * }
     *
     * Esse recurso existe, mas é pouco usado e pode deixar o código
     * difícil de acompanhar.
     *
     *
     * Outra curiosidade: o continue dentro de um switch que está
     * dentro de um laço é permitido. Nesse caso, ele não se refere
     * ao switch, e sim ao laço que o envolve.
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * O continue PULA o restante da iteração atual e segue para a
     * próxima.
     *
     * Ele NÃO encerra o laço.
     *
     *
     * Quando o Java encontra um continue:
     *
     * - ignora as instruções abaixo dele naquela iteração;
     *
     * - no for, executa a atualização;
     *
     * - testa a condição do laço novamente.
     *
     *
     * Pode ser usado em:
     *
     * for, while e do while.
     *
     * Não pode ser usado para encerrar um case de switch.
     *
     *
     * Cuidado no while: se o continue vier antes da atualização, o
     * laço pode se tornar infinito.
     *
     *
     * Escolhendo a palavra-chave:
     *
     * PULAR ESTE ITEM E SEGUIR → continue
     *
     * PARAR O LAÇO INTEIRO     → break
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - Branching Statements:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/branch.html
     *
     * - Java Language Specification - The continue Statement:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html#jls-14.16
     */
}
