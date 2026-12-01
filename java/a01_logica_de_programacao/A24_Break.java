package a01_logica_de_programacao;
/**
 * A24 - break
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A24
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  switch, Estruturas de Repetição, while, do while,
 *                 for
 * @proximos       continue
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A24_Break {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * O break é uma palavra-chave que INTERROMPE imediatamente a
     * execução de um laço ou de um switch.
     *
     * Quando o Java encontra um break:
     *
     * - para de executar o bloco atual;
     *
     * - não testa mais a condição do laço;
     *
     * - continua a execução logo APÓS a estrutura.
     *
     *
     * Já conhecemos o break da aula de switch, onde ele impede que
     * o Java "caia" nos próximos cases.
     *
     * Nesta aula, veremos o break dentro de laços:
     *
     * for (int numero = 1; numero <= 10; numero++) {
     *
     *     if (numero == 4) {
     *         break;
     *     }
     *
     *     System.out.println(numero);
     * }
     *
     * Resultado:
     *
     * 1
     * 2
     * 3
     *
     * Quando numero chega a 4, o break encerra o for, mesmo que a
     * condição numero <= 10 ainda seja verdadeira.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * A estrutura mais comum é:
     *
     * laço (condicao) {
     *
     *     if (condicaoDeInterrupcao) {
     *         break;
     *     }
     *
     *     // Instruções normais do laço.
     * }
     *
     *
     * O break quase sempre aparece dentro de um if.
     *
     * Sem o if, o break seria executado logo na primeira iteração,
     * e o laço não teria motivo para existir.
     *
     *
     * O Java executa em etapas:
     *
     * 1. executa o laço normalmente;
     *
     * 2. quando a condição do if se torna true, encontra o break;
     *
     * 3. sai do laço IMEDIATAMENTE;
     *
     * 4. as instruções abaixo do break naquela iteração NÃO são
     *    executadas;
     *
     * 5. a atualização do for e a condição do laço NÃO são
     *    executadas novamente;
     *
     * 6. o programa continua após o laço.
     */


    /*
     * ONDE O BREAK PODE SER USADO?
     * -------------------------------------------------------------
     * O break pode ser usado dentro de:
     *
     * - for;
     * - while;
     * - do while;
     * - switch.
     *
     *
     * Fora dessas estruturas, ele gera ERRO DE COMPILAÇÃO.
     *
     * Exemplo que não compila:
     *
     * if (saldo < 0) {
     *     break;
     * }
     *
     * O compilador apresenta um erro semelhante a:
     *
     * break outside switch or loop
     *
     * O break não serve para "sair de um if". Ele sai do laço ou do
     * switch que envolve o if.
     */


    /*
     * O BREAK ENCERRA O LAÇO MAIS PRÓXIMO
     * -------------------------------------------------------------
     * Quando existe um laço dentro de outro laço, o break encerra
     * apenas o laço MAIS PRÓXIMO, ou seja, aquele em que ele está
     * diretamente.
     *
     * Exemplo:
     *
     * for (int andar = 1; andar <= 3; andar++) {
     *
     *     for (int sala = 1; sala <= 5; sala++) {
     *
     *         if (sala == 3) {
     *             break;
     *         }
     *
     *         System.out.println("Andar " + andar + ", sala " + sala);
     *     }
     * }
     *
     * O break encerra apenas o laço das SALAS.
     *
     * O laço dos ANDARES continua normalmente.
     *
     * Resultado:
     *
     * Andar 1, sala 1
     * Andar 1, sala 2
     * Andar 2, sala 1
     * Andar 2, sala 2
     * Andar 3, sala 1
     * Andar 3, sala 2
     */


    /*
     * FLUXO DE EXECUÇÃO
     * -------------------------------------------------------------
     *
     *          +----------> condição do laço?
     *          |             /          \
     *          |          true          false
     *          |           |              |
     *          |           v              |
     *          |   condição do break?     |
     *          |     /          \         |
     *          |  false         true      |
     *          |    |             |       |
     *          |    v             |       |
     *          |  resto do        |       |
     *          |  bloco           |       |
     *          |    |             |       |
     *          +----+             v       v
     *                      continua após o laço
     *
     * O break cria uma segunda saída do laço, além da condição
     * principal.
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Em muitas situações, o laço é feito para PROCURAR algo.
     *
     * Por exemplo:
     *
     * - procurar o primeiro pedido atrasado;
     *
     * - procurar o primeiro número que atende a uma regra;
     *
     * - procurar a senha correta entre tentativas;
     *
     * - verificar produtos até encontrar um com defeito.
     *
     *
     * Quando o item é encontrado, não faz sentido continuar
     * procurando.
     *
     * Sem o break, o laço continuaria executando até o fim,
     * gastando tempo com iterações desnecessárias.
     *
     * O break existe para dizer:
     *
     * "Já encontrei o que precisava. Pode parar aqui."
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Utilize break quando:
     *
     * - o laço procura algo e deve parar assim que encontrar;
     *
     * - surge uma situação que torna as próximas iterações
     *   desnecessárias ou inválidas;
     *
     * - a condição de saída só pode ser verificada no meio do
     *   bloco;
     *
     * - dentro de um switch, para encerrar cada case.
     *
     *
     * É muito comum utilizar break para:
     *
     * - buscas;
     * - interromper processamentos com erro;
     * - encerrar menus com opção "sair";
     * - limitar tentativas.
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     *
     * 1. QUANDO A PRÓPRIA CONDIÇÃO DO LAÇO RESOLVE
     *
     * Exemplo:
     *
     * int contador = 1;
     *
     * while (true) {
     *     if (contador > 5) {
     *         break;
     *     }
     *     contador++;
     * }
     *
     * A mesma regra é muito mais clara como:
     *
     * while (contador <= 5) {
     *     contador++;
     * }
     *
     *
     * 2. QUANDO EXISTIREM VÁRIOS BREAKS ESPALHADOS
     *
     * Muitos pontos de saída fazem o leitor perder o controle de
     * quando e por que o laço termina.
     *
     *
     * 3. PARA "CONSERTAR" UMA CONDIÇÃO MAL ESCRITA
     *
     * Se o laço só funciona com um break, talvez a condição
     * principal precise ser revista.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Evita iterações desnecessárias depois que o objetivo é
     *   alcançado.
     * - Deixa buscas mais eficientes.
     * - Permite sair do laço a partir do meio do bloco.
     * - Simplifica laços que dependem de uma condição verificada
     *   durante o processamento.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - Cria uma saída extra, além da condição do laço.
     * - Vários breaks dificultam entender quando o laço termina.
     * - Em laços aninhados, encerra apenas o laço mais próximo, o
     *   que pode confundir.
     * - Pode esconder uma condição principal mal escrita.
     */


    /*
     * SABER SE ENCONTROU OU NÃO
     * -------------------------------------------------------------
     * Quando um laço de busca termina, existem duas possibilidades:
     *
     * - o laço terminou por causa do break → ENCONTROU;
     *
     * - o laço terminou pela condição → NÃO ENCONTROU.
     *
     * Para saber qual delas aconteceu, é comum usar uma variável
     * boolean declarada ANTES do laço:
     *
     * boolean encontrado = false;
     *
     * for (...) {
     *     if (itemProcurado) {
     *         encontrado = true;
     *         break;
     *     }
     * }
     *
     * if (encontrado) {
     *     System.out.println("Item encontrado");
     * } else {
     *     System.out.println("Item não encontrado");
     * }
     *
     * Essa variável é chamada de FLAG (bandeira): ela "levanta a
     * bandeira" quando o item é encontrado.
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. USE BREAK PARA BUSCAS E INTERRUPÇÕES REAIS
     *
     * O break deve representar um motivo claro para parar.
     *
     *
     * 2. PREFIRA UM ÚNICO BREAK POR LAÇO
     *
     * Um ponto de saída extra é fácil de entender. Vários pontos
     * de saída, não.
     *
     *
     * 3. COLOQUE O BREAK PERTO DO INÍCIO DO BLOCO, QUANDO POSSÍVEL
     *
     * Assim fica claro, logo de cara, em que situação o laço é
     * interrompido.
     *
     *
     * 4. USE UMA FLAG PARA SABER SE A BUSCA DEU CERTO
     *
     * Depois do laço, a flag informa se o break aconteceu.
     *
     *
     * 5. NÃO SUBSTITUA UMA BOA CONDIÇÃO POR WHILE (TRUE) + BREAK
     *
     * Use while (true) apenas quando a saída realmente só puder ser
     * decidida no meio do bloco.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. ABUSAR DO BREAK
     *
     * Exemplo:
     *
     * while (true) {
     *     if (tentativa > 3) {
     *         break;
     *     }
     *     if (senhaCorreta) {
     *         break;
     *     }
     *     if (usuarioBloqueado) {
     *         break;
     *     }
     *     tentativa++;
     * }
     *
     * O código funciona, mas para entender quando o laço termina é
     * preciso procurar todos os breaks espalhados pelo bloco.
     *
     * A regra completa pode ficar na própria condição:
     *
     * while (tentativa <= 3 && !senhaCorreta && !usuarioBloqueado) {
     *     ...
     * }
     *
     * O problema não é de funcionamento.
     *
     * O problema é de LEGIBILIDADE.
     */


    /*
     * 2. USAR BREAK FORA DE UM LAÇO OU SWITCH
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * if (idade < 18) {
     *     break;
     * }
     *
     * Resultado:
     *
     * break outside switch or loop
     */


    /*
     * 3. ESCREVER INSTRUÇÕES LOGO DEPOIS DO BREAK
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * while (true) {
     *     break;
     *     System.out.println("Nunca executa");
     * }
     *
     * O compilador apresenta um erro semelhante a:
     *
     * unreachable statement
     *
     * Nenhuma instrução logo após o break, dentro do mesmo bloco,
     * pode ser alcançada.
     */


    /*
     * 4. ACHAR QUE O BREAK ENCERRA TODOS OS LAÇOS
     * -------------------------------------------------------------
     * Em laços aninhados, o break encerra apenas o laço onde está.
     *
     * Se o objetivo era parar tudo, o laço externo continuará
     * executando.
     *
     * Uma solução simples é usar uma flag, verificada também na
     * condição do laço externo.
     */


    /*
     * 5. ESQUECER DE TRATAR O CASO "NÃO ENCONTRADO"
     * -------------------------------------------------------------
     * Exemplo:
     *
     * for (int codigo = 1; codigo <= 100; codigo++) {
     *     if (codigo == codigoProcurado) {
     *         System.out.println("Encontrado");
     *         break;
     *     }
     * }
     *
     * Se o código não existir, o programa simplesmente não exibe
     * nada.
     *
     * O usuário fica sem saber se a busca terminou ou falhou.
     *
     * Use uma flag para informar também quando o item não for
     * encontrado.
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine que você perdeu a chave de casa e está procurando nas
     * gavetas de um móvel com 10 gavetas.
     *
     * Você abre a primeira, a segunda, a terceira...
     *
     * Na quarta gaveta, encontra a chave.
     *
     * Você continua abrindo as gavetas 5 a 10?
     *
     * Não. Você para de procurar.
     *
     *
     * O break funciona da mesma forma:
     *
     * - abrir cada gaveta é uma iteração;
     *
     * - "encontrei a chave?" é a condição do break;
     *
     * - parar de procurar é o break.
     *
     *
     * E o abuso do break?
     *
     * É ter dez motivos diferentes para parar de procurar,
     * espalhados pela busca, sem que ninguém consiga explicar
     * quando a busca realmente termina.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - INTERROMPENDO UM FOR
        // -------------------------------------------------

        for (int numero = 1; numero <= 10; numero++) {

            if (numero == 4) {
                break;
            }

            System.out.println("Número: " + numero);
        }

        System.out.println("Laço encerrado pelo break");

        /*
         * numero = 1, 2, 3 → exibidos
         *
         * numero = 4 → break → o for termina
         *
         * Os números de 4 a 10 não são processados.
         */


        // -------------------------------------------------
        // EXEMPLO 2 - BUSCA COM BREAK
        // -------------------------------------------------

        int codigoProcurado = 1047;
        boolean pedidoEncontrado = false;
        int verificacoes = 0;

        for (int codigoPedido = 1001; codigoPedido <= 1100; codigoPedido++) {
            verificacoes++;

            if (codigoPedido == codigoProcurado) {
                pedidoEncontrado = true;
                break;
            }
        }

        if (pedidoEncontrado) {
            System.out.println(
                    "Pedido " + codigoProcurado + " encontrado após "
                            + verificacoes + " verificações"
            );
        } else {
            System.out.println("Pedido " + codigoProcurado + " não encontrado");
        }

        /*
         * Existem 100 códigos possíveis (1001 a 1100).
         *
         * O pedido foi encontrado na 47ª verificação.
         *
         * Graças ao break, as outras 53 verificações não foram
         * feitas.
         *
         * A variável pedidoEncontrado é a FLAG que informa, depois
         * do laço, se a busca teve sucesso.
         */


        // -------------------------------------------------
        // EXEMPLO 3 - PRIMEIRO NÚMERO QUE ATENDE A UMA REGRA
        // -------------------------------------------------

        int primeiroMultiplo = 0;

        for (int numero = 50; numero <= 100; numero++) {

            if (numero % 7 == 0) {
                primeiroMultiplo = numero;
                break;
            }
        }

        System.out.println(
                "Primeiro múltiplo de 7 a partir de 50: " + primeiroMultiplo
        );

        /*
         * 50 % 7 → 1
         * 51 % 7 → 2
         * ...
         * 56 % 7 → 0 → encontrado → break
         *
         * Resultado: 56
         */


        // -------------------------------------------------
        // EXEMPLO 4 - BREAK EM UM WHILE
        // -------------------------------------------------

        double saldoConta = 500.0;
        int saqueAtual = 1;

        while (saqueAtual <= 10) {
            double valorSaque = 120.0;

            if (valorSaque > saldoConta) {
                System.out.println(
                        "Saque " + saqueAtual
                                + " recusado: saldo insuficiente. Operação"
                                + " encerrada."
                );
                break;
            }

            saldoConta = saldoConta - valorSaque;
            System.out.println(
                    "Saque " + saqueAtual + " realizado. Saldo: R$ "
                            + saldoConta
            );

            saqueAtual++;
        }

        /*
         * O laço previa até 10 saques.
         *
         * No 5º saque, o saldo (R$ 20.0) não é suficiente e o break
         * interrompe a operação.
         *
         * Observe que as instruções abaixo do break NÃO foram
         * executadas nessa iteração: o saldo não ficou negativo.
         */


        // -------------------------------------------------
        // EXEMPLO 5 - BREAK EM LAÇOS ANINHADOS
        // -------------------------------------------------

        for (int andar = 1; andar <= 3; andar++) {

            for (int sala = 1; sala <= 5; sala++) {

                if (sala == 3) {
                    break;
                }

                System.out.println(
                        "Andar " + andar + ", sala " + sala + " vistoriada"
                );
            }
        }

        /*
         * O break encerra apenas o laço das salas.
         *
         * Em cada andar, são vistoriadas as salas 1 e 2.
         *
         * O laço dos andares continua até o andar 3.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - INTERROMPER ASSIM QUE ENCONTRAR
        // -------------------------------------------------

        int temperaturaLimite = 80;
        int temperaturaAtual = 62;
        boolean alarmeAcionado = false;

        for (int leitura = 1; leitura <= 20; leitura++) {
            temperaturaAtual = temperaturaAtual + 4;

            if (temperaturaAtual > temperaturaLimite) {
                alarmeAcionado = true;
                System.out.println(
                        "Exemplo correto: leitura " + leitura + " = "
                                + temperaturaAtual + "°C. Alarme acionado!"
                );
                break;
            }

            System.out.println(
                    "Exemplo correto: leitura " + leitura + " = "
                            + temperaturaAtual + "°C"
            );
        }

        if (!alarmeAcionado) {
            System.out.println(
                    "Exemplo correto: temperatura dentro do limite"
                            + " em todas as leituras"
            );
        }

        /*
         * Um único break, com um motivo claro:
         *
         * a temperatura passou do limite.
         *
         * A flag alarmeAcionado permite tratar também o caso em que
         * o limite nunca é ultrapassado.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - BREAK DESNECESSÁRIO E EXCESSIVO
        // -------------------------------------------------

        int tentativaLogin = 1;
        boolean senhaCorreta = false;
        boolean usuarioBloqueado = false;

        while (true) {

            if (tentativaLogin > 3) {
                break;
            }

            if (senhaCorreta) {
                break;
            }

            if (usuarioBloqueado) {
                break;
            }

            System.out.println(
                    "Exemplo incorreto: tentativa de login " + tentativaLogin
            );

            if (tentativaLogin == 2) {
                senhaCorreta = true;
            }

            tentativaLogin++;
        }

        /*
         * O resultado é:
         *
         * Exemplo incorreto: tentativa de login 1
         * Exemplo incorreto: tentativa de login 2
         *
         * O laço funciona, mas para descobrir quando ele termina é
         * preciso ler o bloco inteiro e encontrar os três breaks.
         *
         * A condição while (true) não diz nada sobre a regra.
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador.
         *
         * O problema está na LEGIBILIDADE: a regra de parada ficou
         * espalhada em vários pontos do laço.
         */


        // ✔ FORMA MAIS ADEQUADA PARA O CASO ANTERIOR

        int tentativaAcesso = 1;
        boolean acessoLiberado = false;
        boolean contaBloqueada = false;

        while (tentativaAcesso <= 3 && !acessoLiberado && !contaBloqueada) {

            System.out.println(
                    "Forma adequada: tentativa de login " + tentativaAcesso
            );

            if (tentativaAcesso == 2) {
                acessoLiberado = true;
            }

            tentativaAcesso++;
        }

        /*
         * O resultado é o mesmo.
         *
         * Agora, toda a regra de parada está na condição do while:
         *
         * - ainda há tentativas;
         * - o acesso ainda não foi liberado;
         * - a conta não está bloqueada.
         *
         * Nenhum break foi necessário.
         */


        // -------------------------------------------------
        // ❌ EXEMPLOS QUE NÃO COMPILAM
        // -------------------------------------------------

        // if (saldoConta < 0) { break; }
        // → "break outside switch or loop": só vale em laço ou switch.

        // while (true) { break; System.out.println("Nunca executa"); }
        // → "unreachable statement": nada pode vir logo após o break.

        /*
         * As linhas acima estão comentadas de propósito.
         *
         * Se forem descomentadas, o programa NÃO compila.
         */


        // -------------------------------------------------
        // EXEMPLO 6 - CONTINUIDADE DO PROGRAMA
        // -------------------------------------------------

        for (int caixa = 1; caixa <= 10; caixa++) {

            if (caixa == 3) {
                System.out.println(
                        "Caixa " + caixa
                                + " com defeito. Inspeção interrompida."
                );
                break;
            }

            System.out.println("Caixa " + caixa + " aprovada");
        }

        System.out.println("Relatório de inspeção gerado");

        /*
         * Depois do break, o programa continua normalmente a partir
         * da primeira instrução após o laço.
         */
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Uma loja tem produtos com códigos de 1 a 50.
     *
     * O produto com código 23 está em falta.
     *
     * Crie um programa que verifique os produtos em ordem e:
     *
     * - exiba "Produto X disponível" para cada produto verificado;
     *
     * - ao encontrar o produto em falta, exiba
     *   "Produto 23 em falta. Verificação interrompida."
     *   e interrompa o laço.
     *
     *
     * Utilize:
     *
     * for
     * if
     * break
     *
     *
     * Antes de escrever o código, responda:
     *
     * 1 → Quantos produtos serão exibidos como disponíveis?
     *
     * 2 → O break deve vir antes ou depois do println de produto
     *     disponível? Por quê?
     *
     * 3 → O que aconteceria sem o break?
     *
     *
     * DESAFIO:
     *
     * Procure o primeiro número entre 100 e 200 que seja divisível
     * por 9 E por 11 ao mesmo tempo.
     *
     * Utilize:
     *
     * - uma flag para saber se o número foi encontrado;
     *
     * - break para parar assim que encontrar.
     *
     * Exiba o número encontrado ou "Nenhum número encontrado".
     *
     * Depois, altere o intervalo para 100 a 150 e veja a mensagem de
     * "não encontrado" funcionando.
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * O Java permite dar um NOME a um laço e usar esse nome no
     * break para encerrar um laço externo:
     *
     * externo:
     * for (int i = 1; i <= 3; i++) {
     *     for (int j = 1; j <= 3; j++) {
     *         if (j == 2) {
     *             break externo;
     *         }
     *     }
     * }
     *
     * Esse recurso é chamado de LABELED BREAK (break com rótulo).
     *
     * Ele existe, mas é pouco usado: na maioria das vezes, uma flag
     * ou a separação do código em funções deixa a lógica mais clara.
     *
     *
     * Outra curiosidade: o break do switch e o break dos laços são a
     * mesma palavra-chave, com o mesmo comportamento: encerrar a
     * estrutura mais próxima que pode ser interrompida.
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * O break interrompe imediatamente um laço ou um switch.
     *
     * Quando o Java encontra um break:
     *
     * - ignora o restante do bloco;
     *
     * - não testa mais a condição do laço;
     *
     * - continua após a estrutura.
     *
     *
     * Ele pode ser usado em:
     *
     * for, while, do while e switch.
     *
     * Fora deles, não compila.
     *
     *
     * Em laços aninhados, encerra apenas o laço MAIS PRÓXIMO.
     *
     *
     * Use break para:
     *
     * - buscas;
     * - interrupções com motivo claro.
     *
     * Use uma FLAG para saber, depois do laço, se o break aconteceu.
     *
     *
     * Evite:
     *
     * - vários breaks no mesmo laço;
     *
     * - while (true) + break quando a condição do laço resolveria.
     *
     *
     * Portanto:
     *
     * ENCONTROU O QUE PROCURAVA? BREAK.
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - Branching Statements:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/branch.html
     *
     * - Java Language Specification - The break Statement:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html#jls-14.15
     */
}
