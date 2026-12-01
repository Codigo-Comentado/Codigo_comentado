package a01_logica_de_programacao;

import java.util.Scanner;

/**
 * A22 - do while
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A22
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Operadores Lógicos, Entrada de Dados, switch,
 *                 Estruturas de Repetição, while
 * @proximos       for
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A22_DoWhile {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * O do while é uma estrutura de repetição que executa o bloco
     * PRIMEIRO e testa a condição DEPOIS.
     *
     * Por isso, o bloco é executado PELO MENOS UMA VEZ, mesmo que a
     * condição seja falsa desde o início.
     *
     * "do" significa "faça".
     *
     * Leitura:
     *
     * "FAÇA isto, ENQUANTO a condição for verdadeira."
     *
     *
     * Exemplo:
     *
     * int contador = 1;
     *
     * do {
     *     System.out.println("Contador: " + contador);
     *     contador = contador + 1;
     * } while (contador <= 3);
     *
     * Resultado:
     *
     * Contador: 1
     * Contador: 2
     * Contador: 3
     *
     * Nesse caso, o resultado é igual ao do while.
     *
     * A diferença aparece quando a condição já começa falsa.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * A estrutura básica é:
     *
     * do {
     *
     *     // Executado pelo menos uma vez.
     *
     * } while (condicao);
     *
     *
     * Observe dois detalhes:
     *
     * - a condição fica no FINAL da estrutura;
     *
     * - depois do while (condicao) existe um PONTO E VÍRGULA.
     *
     *
     * O Java executa o do while em etapas:
     *
     * 1. executa o bloco inteiro;
     *
     * 2. avalia a condição;
     *
     * 3. se ela for true, VOLTA para o início do bloco;
     *
     * 4. se ela for false, continua a execução após a estrutura.
     */


    /*
     * A CONDIÇÃO É TESTADA NO FINAL
     * -------------------------------------------------------------
     * Esta é a principal característica do do while.
     *
     * Exemplo com a condição já falsa:
     *
     * int estoque = 0;
     *
     * do {
     *     System.out.println("Executou o bloco");
     * } while (estoque > 0);
     *
     * Avaliação:
     *
     * 1. executa o bloco → "Executou o bloco"
     *
     * 2. testa: 0 > 0 → false
     *
     * 3. sai da estrutura
     *
     *
     * O bloco foi executado UMA vez, mesmo com a condição falsa.
     *
     * O do while executa de UMA a muitas vezes.
     */


    /*
     * WHILE E DO WHILE
     * -------------------------------------------------------------
     *
     * WHILE:
     *
     * while (condicao) {
     *     ...
     * }
     *
     * → testa a condição ANTES;
     *
     * → pode executar ZERO vezes.
     *
     *
     * DO WHILE:
     *
     * do {
     *     ...
     * } while (condicao);
     *
     * → testa a condição DEPOIS;
     *
     * → executa PELO MENOS UMA vez.
     *
     *
     * Quando a condição começa verdadeira, os dois produzem o mesmo
     * resultado.
     *
     * A diferença está apenas na PRIMEIRA execução.
     *
     *
     * Uma regra prática:
     *
     * "A ação pode não acontecer nenhuma vez?"
     *
     * Sim → while
     *
     * "A ação precisa acontecer pelo menos uma vez para depois
     * decidir se repete?"
     *
     * Sim → do while
     */


    /*
     * FLUXO DE EXECUÇÃO
     * -------------------------------------------------------------
     *
     *              +-------------------+
     *              |                   |
     *              v                   |
     *       executa o bloco            |
     *              |                   |
     *              v                   |
     *          condição? ---- true ----+
     *              |
     *            false
     *              |
     *              v
     *     continua após o do while
     *
     * Compare com o while: lá, a condição é o PRIMEIRO passo.
     *
     * Aqui, o bloco é o primeiro passo.
     */


    /*
     * O CASO CLÁSSICO: MENUS E VALIDAÇÃO DE ENTRADA
     * -------------------------------------------------------------
     * O do while é muito utilizado quando precisamos:
     *
     * 1. mostrar algo ou pedir um dado;
     *
     * 2. verificar o que foi recebido;
     *
     * 3. repetir se o dado for inválido.
     *
     * Exemplo conceitual:
     *
     * faça:
     *     exibir o menu
     *     ler a opção
     * enquanto a opção for inválida
     *
     *
     * Não faz sentido testar a opção ANTES de exibir o menu, porque
     * o usuário ainda não escolheu nada.
     *
     * A primeira execução é obrigatória.
     *
     *
     * Com while, seria necessário repetir a leitura antes do laço
     * ou inventar um valor inicial artificial para a variável.
     *
     * O do while representa essa situação de forma natural.
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Existem regras do mundo real em que a ação vem antes da
     * verificação:
     *
     * - exibir o menu e depois perguntar se o usuário quer sair;
     *
     * - pedir a senha e depois verificar se está correta;
     *
     * - jogar uma rodada e depois perguntar se quer jogar de novo;
     *
     * - pedir um valor e depois verificar se ele é válido.
     *
     * Em todas elas, a verificação depende de algo que só existe
     * DEPOIS da primeira execução.
     *
     * O do while existe para representar essas situações sem
     * código duplicado.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Utilize do while quando:
     *
     * - o bloco precisa ser executado pelo menos uma vez;
     *
     * - a condição depende de algo produzido dentro do próprio
     *   bloco, como um valor digitado;
     *
     * - a regra pode ser descrita como "faça ... e repita enquanto
     *   ...".
     *
     *
     * É muito comum utilizar do while para:
     *
     * - menus de opções;
     * - validação de dados digitados;
     * - perguntas do tipo "deseja continuar?";
     * - rodadas de jogos;
     * - novas tentativas de uma operação.
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     *
     * 1. QUANDO A PRIMEIRA EXECUÇÃO PODE NÃO SER PERMITIDA
     *
     * Vender um produto sem estoque, sacar sem saldo ou processar
     * uma fila vazia são ações que precisam ser verificadas ANTES.
     *
     * Nesses casos, use while.
     *
     *
     * 2. QUANDO A QUANTIDADE DE REPETIÇÕES É CONHECIDA
     *
     * Para contar de 1 a 10, o for (próxima aula) costuma ser mais
     * claro.
     *
     *
     * 3. APENAS PARA "GARANTIR" QUE O CÓDIGO RODE
     *
     * Se o bloco não precisa obrigatoriamente executar uma vez, o
     * while comum é mais seguro e mais fácil de entender.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Garante pelo menos uma execução do bloco.
     * - Ideal para menus e validação de entradas.
     * - Evita ler o mesmo dado antes e dentro do laço.
     * - Representa diretamente regras do tipo "faça e repita se
     *   necessário".
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - Executa o bloco mesmo quando a condição já é falsa.
     * - Pode realizar uma ação que não deveria acontecer.
     * - A condição fica no final, o que exige atenção na leitura.
     * - Exige o ponto e vírgula após o while, que é fácil de
     *   esquecer.
     * - Também pode gerar laço infinito sem atualização.
     */


    /*
     * A VARIÁVEL DA CONDIÇÃO DEVE SER DECLARADA ANTES
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * do {
     *     int opcao = scanner.nextInt();
     * } while (opcao < 1 || opcao > 3);
     *
     * O compilador apresenta um erro semelhante a:
     *
     * cannot find symbol
     *
     * A variável opcao foi declarada DENTRO das chaves do bloco e
     * deixa de existir quando o bloco termina.
     *
     * A condição, que fica fora das chaves, não consegue enxergá-la.
     *
     * Correto:
     *
     * int opcao;
     *
     * do {
     *     opcao = scanner.nextInt();
     * } while (opcao < 1 || opcao > 3);
     *
     * O assunto "onde uma variável existe" será aprofundado na aula
     * de Escopo de Variáveis.
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. USE DO WHILE SOMENTE QUANDO A PRIMEIRA EXECUÇÃO FOR
     *    OBRIGATÓRIA
     *
     * Se a ação pode não acontecer, prefira while.
     *
     *
     * 2. NÃO ESQUEÇA O PONTO E VÍRGULA
     *
     * } while (condicao);
     *
     *
     * 3. DECLARE A VARIÁVEL DA CONDIÇÃO ANTES DO DO
     *
     * Assim ela pode ser usada no while do final.
     *
     *
     * 4. INFORME O USUÁRIO SOBRE ENTRADAS INVÁLIDAS
     *
     * Em validações, exiba uma mensagem explicando o erro antes de
     * pedir o valor novamente.
     *
     *
     * 5. MANTENHA A CONDIÇÃO VISÍVEL
     *
     * Como a condição fica no fim, blocos muito longos fazem o
     * leitor perder de vista quando o laço termina.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. ESQUECER O PONTO E VÍRGULA APÓS O WHILE
     *
     * Exemplo que não compila:
     *
     * do {
     *     contador = contador + 1;
     * } while (contador < 3)
     *
     * O compilador apresenta um erro semelhante a:
     *
     * ';' expected
     *
     * No while comum, o ; depois da condição é um ERRO DE LÓGICA.
     *
     * No do while, o ; depois da condição é OBRIGATÓRIO.
     */


    /*
     * 2. USAR DO WHILE QUANDO A PRIMEIRA EXECUÇÃO NÃO DEVERIA
     *    ACONTECER
     * -------------------------------------------------------------
     * Exemplo:
     *
     * int estoque = 0;
     *
     * do {
     *     System.out.println("Produto vendido");
     *     estoque = estoque - 1;
     * } while (estoque > 0);
     *
     * Resultado:
     *
     * "Produto vendido"
     *
     * e o estoque passa a ser -1.
     *
     * Um produto foi vendido sem existir em estoque.
     *
     * O código compila.
     *
     * O problema é de ESCOLHA DE ESTRUTURA: a verificação precisava
     * acontecer ANTES da venda, então o correto seria while.
     */


    /*
     * 3. DECLARAR A VARIÁVEL DA CONDIÇÃO DENTRO DO BLOCO
     * -------------------------------------------------------------
     * Como vimos, a variável declarada dentro das chaves não pode
     * ser usada na condição do final.
     *
     * Resultado: cannot find symbol.
     */


    /*
     * 4. ESQUECER A ATUALIZAÇÃO (LAÇO INFINITO)
     * -------------------------------------------------------------
     * Exemplo:
     *
     * int rodada = 1;
     *
     * do {
     *     System.out.println("Rodada " + rodada);
     * } while (rodada <= 3);
     *
     * rodada nunca muda.
     *
     * Assim como no while, a condição é sempre true e o laço é
     * infinito.
     */


    /*
     * 5. INVERTER A CONDIÇÃO DE VALIDAÇÃO
     * -------------------------------------------------------------
     * Em validações, a condição do do while descreve quando REPETIR,
     * ou seja, quando o valor é INVÁLIDO.
     *
     * Para aceitar opções de 1 a 3:
     *
     * Correto:
     *
     * } while (opcao < 1 || opcao > 3);
     *
     * → repete enquanto a opção estiver FORA da faixa.
     *
     * Incorreto:
     *
     * } while (opcao >= 1 && opcao <= 3);
     *
     * → repete justamente quando a opção é VÁLIDA, e aceita qualquer
     *   valor inválido.
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine uma degustação em um mercado.
     *
     * O atendente oferece uma amostra e só DEPOIS pergunta:
     *
     * "Quer provar mais uma?"
     *
     * Você sempre prova pelo menos uma amostra.
     *
     * Só depois de provar é possível decidir se quer repetir.
     *
     *
     * O do while funciona da mesma forma:
     *
     * - provar a amostra é o bloco;
     *
     * - "quer provar mais uma?" é a condição;
     *
     * - a pergunta acontece DEPOIS de cada amostra.
     *
     *
     * Agora imagine um caixa eletrônico.
     *
     * Ele precisa verificar o saldo ANTES de liberar o dinheiro.
     *
     * Liberar primeiro e verificar depois seria um problema.
     *
     * Esse é um caso para while, e não para do while.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - CONTAGEM COM DO WHILE
        // -------------------------------------------------

        int contador = 1;

        do {
            System.out.println("Contador: " + contador);
            contador = contador + 1;
        } while (contador <= 3);

        /*
         * Quando a condição começa verdadeira, o resultado é o mesmo
         * de um while:
         *
         * 1, 2, 3
         */


        // -------------------------------------------------
        // EXEMPLO 2 - WHILE x DO WHILE COM CONDIÇÃO FALSA
        // -------------------------------------------------

        int tentativasRestantes = 0;

        while (tentativasRestantes > 0) {
            System.out.println("while: executou o bloco");
            tentativasRestantes = tentativasRestantes - 1;
        }

        System.out.println("while: o bloco foi executado 0 vezes");

        do {
            System.out.println("do while: executou o bloco");
            tentativasRestantes = tentativasRestantes - 1;
        } while (tentativasRestantes > 0);

        System.out.println("do while: o bloco foi executado 1 vez");

        /*
         * As duas estruturas usaram a mesma condição:
         *
         * tentativasRestantes > 0
         *
         * Ela era false desde o início.
         *
         * while    → testou antes → não executou
         *
         * do while → executou antes de testar → executou uma vez
         */


        // -------------------------------------------------
        // EXEMPLO 3 - RODADAS DE UM JOGO
        // -------------------------------------------------

        int rodada = 1;
        int totalRodadas = 3;

        do {
            System.out.println(
                    "Iniciando rodada " + rodada + " de " + totalRodadas
            );
            rodada = rodada + 1;
        } while (rodada <= totalRodadas);

        System.out.println("Fim de jogo");


        // -------------------------------------------------
        // EXEMPLO 4 - TENTATIVAS DE CONEXÃO
        // -------------------------------------------------

        int tentativaConexao = 0;
        int tentativaQueConecta = 3;
        boolean conectado;

        do {
            tentativaConexao = tentativaConexao + 1;
            conectado = tentativaConexao == tentativaQueConecta;

            System.out.println(
                    "Tentativa " + tentativaConexao + ": "
                            + (conectado ? "conectado" : "falhou")
            );
        } while (!conectado);

        /*
         * A primeira tentativa SEMPRE acontece: não faz sentido
         * verificar se está conectado antes de tentar conectar.
         *
         * A variável conectado foi declarada ANTES do do, para poder
         * ser usada na condição do final.
         *
         * Aqui, a terceira tentativa é a que conecta, simulando uma
         * conexão real.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - PRIMEIRA EXECUÇÃO INDEVIDA
        // -------------------------------------------------

        int estoqueProduto = 0;

        do {
            System.out.println("Exemplo incorreto: produto vendido");
            estoqueProduto = estoqueProduto - 1;
        } while (estoqueProduto > 0);

        System.out.println(
                "Exemplo incorreto: estoque final = " + estoqueProduto
        );

        /*
         * O resultado será:
         *
         * Exemplo incorreto: produto vendido
         * Exemplo incorreto: estoque final = -1
         *
         * Por quê?
         *
         * O do while executou o bloco ANTES de verificar o estoque.
         *
         * Uma venda foi registrada sem existir produto, e o estoque
         * ficou negativo.
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador.
         *
         * O erro está na escolha da estrutura: aqui a verificação
         * precisava acontecer ANTES da ação.
         */


        // ✔ FORMA ADEQUADA PARA O CASO ANTERIOR

        int estoqueDisponivel = 0;

        while (estoqueDisponivel > 0) {
            System.out.println("Produto vendido");
            estoqueDisponivel = estoqueDisponivel - 1;
        }

        System.out.println(
                "Forma adequada: estoque final = " + estoqueDisponivel
        );

        /*
         * Com while, a condição 0 > 0 é testada antes.
         *
         * Nenhuma venda acontece e o estoque continua 0.
         */


        // -------------------------------------------------
        // ❌ EXEMPLOS QUE NÃO COMPILAM
        // -------------------------------------------------

        // do { contador = contador + 1; } while (contador < 3)
        // → falta o ponto e vírgula: ';' expected.

        // do { int opcaoEscolhida = 1; } while (opcaoEscolhida != 1);
        // → opcaoEscolhida só existe dentro do bloco: cannot find symbol.

        /*
         * As linhas acima estão comentadas de propósito.
         *
         * Se forem descomentadas, o programa NÃO compila.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - MENU COM VALIDAÇÃO DE OPÇÃO
        // -------------------------------------------------

        Scanner scanner = new Scanner(System.in);

        int opcaoMenu;

        do {
            System.out.println("===== ATENDIMENTO =====");
            System.out.println("1 - Consultar pedido");
            System.out.println("2 - Trocar produto");
            System.out.println("3 - Falar com atendente");
            System.out.print("Escolha uma opção: ");

            opcaoMenu = scanner.nextInt();

            if (opcaoMenu < 1 || opcaoMenu > 3) {
                System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcaoMenu < 1 || opcaoMenu > 3);

        switch (opcaoMenu) {
            case 1:
                System.out.println("Consultando pedido...");
                break;
            case 2:
                System.out.println("Iniciando troca de produto...");
                break;
            case 3:
                System.out.println("Transferindo para um atendente...");
                break;
            default:
                System.out.println("Opção não reconhecida");
        }

        /*
         * O menu é exibido pelo menos uma vez: o usuário precisa ver
         * as opções antes de escolher.
         *
         * A condição:
         *
         * opcaoMenu < 1 || opcaoMenu > 3
         *
         * descreve quando REPETIR: enquanto a opção for inválida.
         *
         * Exemplo de execução:
         *
         * 7 → "Opção inválida" → menu exibido novamente
         *
         * 2 → opção válida → sai do do while
         *
         * Resultado: "Iniciando troca de produto..."
         *
         * Quando o do while termina, temos a garantia de que a opção
         * é 1, 2 ou 3.
         *
         * Mesmo assim, o default foi mantido, como recomendado na
         * aula de switch: se a validação for alterada no futuro, o
         * programa continua protegido contra valores inesperados.
         */


        // -------------------------------------------------
        // EXEMPLO 5 - "DESEJA CONTINUAR?"
        // -------------------------------------------------

        int pedidosRegistrados = 0;
        int resposta;

        do {
            pedidosRegistrados = pedidosRegistrados + 1;
            System.out.println("Pedido " + pedidosRegistrados + " registrado");

            System.out.print("Registrar outro pedido? (1 - Sim | 0 - Não): ");
            resposta = scanner.nextInt();
        } while (resposta == 1);

        System.out.println(
                "Total de pedidos registrados: " + pedidosRegistrados
        );

        /*
         * O primeiro pedido é sempre registrado.
         *
         * Só depois o programa pergunta se deve repetir.
         *
         * Exemplo de execução:
         *
         * 1 → registra o pedido 2
         *
         * 0 → encerra
         *
         * Total de pedidos registrados: 2
         */

        scanner.close();
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Crie um programa que peça a idade de um usuário para um
     * cadastro.
     *
     * Regras:
     *
     * - a idade deve estar entre 0 e 120;
     *
     * - enquanto o valor estiver fora dessa faixa, exiba:
     *
     *   "Idade inválida. Digite novamente."
     *
     *   e peça a idade de novo;
     *
     * - quando o valor for válido, exiba:
     *
     *   "Idade cadastrada: X"
     *
     *
     * Utilize:
     *
     * Scanner
     * do while
     *
     *
     * Antes de escrever o código, responda:
     *
     * 1 → Por que a primeira leitura precisa acontecer
     *     obrigatoriamente?
     *
     * 2 → Onde a variável idade deve ser declarada?
     *
     * 3 → A condição do while deve descrever a idade válida ou a
     *     inválida?
     *
     * 4 → Escreva a condição usando ||.
     *
     *
     * DESAFIO:
     *
     * Crie um caixa de supermercado que registre preços até o
     * operador decidir encerrar.
     *
     * A cada produto:
     *
     * - leia o preço (em reais inteiros, para simplificar);
     *
     * - some ao total;
     *
     * - pergunte "Registrar outro produto? (1 - Sim | 0 - Não)".
     *
     * Ao final, exiba a quantidade de produtos e o total.
     *
     * Depois responda: nesse problema, faz sentido usar do while?
     * E se o cliente pudesse chegar ao caixa sem nenhum produto?
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * Na maioria dos programas, o while aparece com muito mais
     * frequência do que o do while.
     *
     * Isso não significa que o do while seja menos importante: ele
     * é mais específico.
     *
     * Quando a situação exige "pelo menos uma vez", ele é a forma
     * mais clara de expressar a regra.
     *
     *
     * Outra curiosidade: o ponto e vírgula do do while existe
     * porque essa estrutura termina na CONDIÇÃO, e não no
     * fechamento de um bloco de chaves.
     *
     * Estruturas que terminam com um bloco, como if, while e for,
     * não levam ; depois da chave de fechamento.
     *
     * Já o do while termina em "while (condicao)", e a regra da
     * linguagem exige o ; para encerrá-lo.
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * O do while executa o bloco PRIMEIRO e testa a condição DEPOIS.
     *
     * Estrutura:
     *
     * do {
     *     ...
     * } while (condicao);
     *
     *
     * O Java:
     *
     * - executa o bloco;
     *
     * - testa a condição;
     *
     * - volta ao início do bloco enquanto ela for true.
     *
     *
     * Por isso, o bloco é executado PELO MENOS UMA VEZ.
     *
     *
     * Pontos de atenção:
     *
     * - o ; depois do while (condicao) é obrigatório;
     *
     * - a variável da condição deve ser declarada antes do do;
     *
     * - sem atualização, o laço é infinito.
     *
     *
     * Escolhendo a estrutura:
     *
     * PODE EXECUTAR ZERO VEZES          → while
     *
     * PRECISA EXECUTAR PELO MENOS UMA   → do while
     *
     *
     * O caso clássico do do while é o MENU com VALIDAÇÃO DE
     * ENTRADA.
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - The while and do-while Statements:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/while.html
     *
     * - Java Language Specification - The do Statement:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html#jls-14.13
     */
}
