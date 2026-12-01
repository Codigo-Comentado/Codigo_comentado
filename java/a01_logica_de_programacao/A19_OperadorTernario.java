package a01_logica_de_programacao;
/**
 * A19 - Operador Ternário
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A19
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Operadores Relacionais, Operadores Lógicos,
 *                 if / else, else if
 * @proximos       Estruturas de Repetição
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A19_OperadorTernario {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * O operador ternário é uma forma resumida de escolher entre
     * DOIS VALORES a partir de uma condição.
     *
     * Na aula de if / else, vimos estruturas como:
     *
     * String situacao;
     *
     * if (idade >= 18) {
     *     situacao = "Maior de idade";
     * } else {
     *     situacao = "Menor de idade";
     * }
     *
     * O objetivo desse if / else é apenas um: atribuir um valor à
     * variável situacao.
     *
     * Com o operador ternário, a mesma decisão pode ser escrita em
     * uma única linha:
     *
     * String situacao = idade >= 18 ? "Maior de idade" : "Menor de idade";
     *
     *
     * Ele recebe o nome de TERNÁRIO porque trabalha com TRÊS partes:
     *
     * 1. a condição;
     * 2. o valor usado quando a condição é true;
     * 3. o valor usado quando a condição é false.
     *
     * É o único operador do Java que trabalha com três operandos.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * A estrutura básica é:
     *
     * condicao ? valorSeVerdadeiro : valorSeFalso
     *
     * Leitura:
     *
     * "A condição é verdadeira? Se sim, use o primeiro valor.
     * Se não, use o segundo."
     *
     *
     * Os símbolos têm papéis diferentes:
     *
     * ?  → separa a condição dos valores
     *
     * :  → separa o valor do true do valor do false
     *
     *
     * O Java executa em etapas:
     *
     * 1. avalia a condição;
     *
     * 2. se ela for true, o resultado é o valor antes dos
     *    dois-pontos;
     *
     * 3. se ela for false, o resultado é o valor depois dos
     *    dois-pontos.
     *
     *
     * Exemplo:
     *
     * int numero = 7;
     *
     * String tipo = numero % 2 == 0 ? "Par" : "Ímpar";
     *
     * Avaliação:
     *
     * 7 % 2 → 1
     *
     * 1 == 0 → false
     *
     * Portanto:
     *
     * tipo = "Ímpar"
     */


    /*
     * O TERNÁRIO É UMA EXPRESSÃO
     * -------------------------------------------------------------
     * Esta é a principal diferença entre o ternário e o if / else.
     *
     * O if / else é uma INSTRUÇÃO: ele escolhe qual BLOCO DE CÓDIGO
     * será executado.
     *
     * O ternário é uma EXPRESSÃO: ele PRODUZ UM VALOR.
     *
     *
     * Por isso, o resultado do ternário precisa ser utilizado:
     *
     * - guardado em uma variável;
     *
     * String status = ativo ? "Ativo" : "Inativo";
     *
     * - ou usado diretamente em outra expressão:
     *
     * System.out.println(ativo ? "Ativo" : "Inativo");
     *
     *
     * O ternário NÃO pode ser usado sozinho para executar ações:
     *
     * idade >= 18 ? System.out.println("Maior") : System.out.println("Menor");
     *
     * Essa linha gera ERRO DE COMPILAÇÃO:
     *
     * not a statement
     *
     * Quando o objetivo é EXECUTAR AÇÕES, a estrutura correta é
     * o if / else.
     */


    /*
     * FLUXO DE EXECUÇÃO
     * -------------------------------------------------------------
     *
     *                        condição?
     *                        /       \
     *                     true       false
     *                      |           |
     *                      v           v
     *              valor antes     valor depois
     *              do ":"          do ":"
     *                      \         /
     *                       \       /
     *                        v     v
     *                   resultado da expressão
     *                            |
     *                            v
     *                  guardado em uma variável
     *                  ou usado em outra expressão
     *
     * Apenas um dos dois valores é escolhido.
     */


    /*
     * OS DOIS VALORES PRECISAM SER COMPATÍVEIS
     * -------------------------------------------------------------
     * Como o ternário produz um valor, os dois resultados possíveis
     * precisam ser compatíveis com o tipo de quem vai recebê-los.
     *
     * Correto:
     *
     * String situacao = idade >= 18 ? "Maior" : "Menor";
     *
     * → os dois valores são String.
     *
     * double desconto = clientePremium ? 0.15 : 0.05;
     *
     * → os dois valores são double.
     *
     *
     * Incorreto:
     *
     * String situacao = idade >= 18 ? "Maior" : 10;
     *
     * → um valor é String e o outro é int.
     *
     * O compilador apresenta um erro semelhante a:
     *
     * incompatible types: bad type in conditional expression
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Muitas decisões do dia a dia de um programa servem apenas
     * para escolher um valor:
     *
     * - "Par" ou "Ímpar";
     * - "Ativo" ou "Inativo";
     * - "Aprovado" ou "Reprovado";
     * - frete grátis ou frete pago;
     * - desconto maior ou desconto menor.
     *
     * Escrever um if / else completo, com cinco ou seis linhas, para
     * cada uma dessas decisões deixaria o código maior do que o
     * necessário.
     *
     * O ternário existe para representar essas escolhas simples de
     * forma curta e direta.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Utilize o ternário quando:
     *
     * - existirem exatamente DOIS valores possíveis;
     *
     * - o objetivo for ESCOLHER UM VALOR, e não executar ações;
     *
     * - a condição for simples e fácil de ler;
     *
     * - a linha continuar clara para quem lê o código.
     *
     *
     * É muito comum utilizar o ternário para:
     *
     * - definir textos de status;
     * - escolher taxas, descontos ou valores de frete;
     * - exibir mensagens curtas;
     * - escolher entre singular e plural;
     * - definir valores padrão.
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     *
     * 1. QUANDO EXISTIREM MAIS DE DOIS CAMINHOS
     *
     * Para três ou mais possibilidades, prefira else if ou switch.
     *
     *
     * 2. QUANDO O OBJETIVO FOR EXECUTAR AÇÕES
     *
     * Exibir mensagens diferentes, atualizar várias variáveis ou
     * executar várias instruções são tarefas do if / else.
     *
     *
     * 3. QUANDO A CONDIÇÃO FOR LONGA OU COMPLEXA
     *
     * Se a condição precisar de vários && e ||, a linha fica
     * difícil de ler. Nesses casos, o if / else deixa a regra mais
     * clara.
     *
     *
     * 4. QUANDO FOR NECESSÁRIO ANINHAR TERNÁRIOS
     *
     * Um ternário dentro de outro ternário compila, mas
     * rapidamente se torna difícil de entender.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Resume um if / else que apenas atribui um valor.
     * - Deixa escolhas simples mais curtas e diretas.
     * - Pode ser usado dentro de outras expressões.
     * - Permite declarar e inicializar a variável na mesma linha.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - Representa apenas dois resultados possíveis.
     * - Não serve para executar blocos de instruções.
     * - Ternários aninhados prejudicam muito a leitura.
     * - Pode ficar confuso quando misturado com outros operadores
     *   sem parênteses.
     */


    /*
     * TERNÁRIO E IF / ELSE
     * -------------------------------------------------------------
     * As duas versões abaixo produzem o mesmo resultado:
     *
     *
     * COM IF / ELSE:
     *
     * double valorFrete;
     *
     * if (valorCompra >= 200.0) {
     *     valorFrete = 0.0;
     * } else {
     *     valorFrete = 25.0;
     * }
     *
     *
     * COM TERNÁRIO:
     *
     * double valorFrete = valorCompra >= 200.0 ? 0.0 : 25.0;
     *
     *
     * Observe que o ternário só foi possível porque os dois blocos
     * do if / else faziam a MESMA coisa: atribuir um valor à MESMA
     * variável.
     *
     * Uma regra prática:
     *
     * ESCOLHER UM ENTRE DOIS VALORES → ternário
     *
     * EXECUTAR UM ENTRE DOIS BLOCOS  → if / else
     */


    /*
     * TERNÁRIO DENTRO DE OUTRAS EXPRESSÕES
     * -------------------------------------------------------------
     * Como o ternário produz um valor, ele pode ser usado dentro de
     * uma concatenação de String.
     *
     * Exemplo:
     *
     * System.out.println("Cliente " + (ativo ? "ativo" : "inativo"));
     *
     * Observe os PARÊNTESES ao redor do ternário.
     *
     * Sem eles:
     *
     * System.out.println("Idade: " + idade >= 18 ? "Maior" : "Menor");
     *
     * o Java primeiro resolve:
     *
     * "Idade: " + idade
     *
     * gerando uma String, e depois tenta comparar essa String com
     * 18 usando >=.
     *
     * Resultado: ERRO DE COMPILAÇÃO.
     *
     * bad operand types for binary operator '>='
     *
     * Os parênteses garantem que o ternário seja resolvido primeiro.
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. USE O TERNÁRIO APENAS PARA ESCOLHAS SIMPLES
     *
     * Se for preciso pensar muito para entender a linha, um
     * if / else provavelmente é a escolha melhor.
     *
     *
     * 2. EVITE TERNÁRIOS ANINHADOS
     *
     * Um ternário dentro de outro dificulta a leitura e a
     * manutenção. Para mais de dois caminhos, use else if.
     *
     *
     * 3. USE PARÊNTESES DENTRO DE CONCATENAÇÕES
     *
     * Prefira:
     *
     * "Status: " + (ativo ? "Ativo" : "Inativo")
     *
     *
     * 4. GUARDE CONDIÇÕES LONGAS EM VARIÁVEIS boolean
     *
     * Em vez de:
     *
     * String acesso = idade >= 18 && possuiIngresso && !bloqueado
     *         ? "Liberado" : "Negado";
     *
     * prefira:
     *
     * boolean podeEntrar = idade >= 18 && possuiIngresso && !bloqueado;
     *
     * String acesso = podeEntrar ? "Liberado" : "Negado";
     *
     *
     * 5. MANTENHA OS DOIS VALORES DO MESMO TIPO
     *
     * Isso evita erros de compilação e conversões inesperadas.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. ANINHAR TERNÁRIOS EM EXCESSO
     *
     * Exemplo:
     *
     * String conceito = nota >= 9 ? "A"
     *         : nota >= 7 ? "B"
     *         : nota >= 5 ? "C"
     *         : "D";
     *
     * O código compila e funciona.
     *
     * Porém, para entender a regra, o leitor precisa separar
     * mentalmente cada ? e cada :.
     *
     * A mesma regra com else if é muito mais clara:
     *
     * if (nota >= 9) {
     *     conceito = "A";
     * } else if (nota >= 7) {
     *     conceito = "B";
     * } else if (nota >= 5) {
     *     conceito = "C";
     * } else {
     *     conceito = "D";
     * }
     *
     * O problema não é de funcionamento.
     *
     * O problema é de LEGIBILIDADE.
     */


    /*
     * 2. USAR O TERNÁRIO PARA EXECUTAR AÇÕES
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * saldo >= valor
     *         ? System.out.println("Aprovado")
     *         : System.out.println("Recusado");
     *
     * O ternário precisa produzir um valor.
     *
     * Correto:
     *
     * System.out.println(saldo >= valor ? "Aprovado" : "Recusado");
     *
     * ou:
     *
     * if (saldo >= valor) {
     *     System.out.println("Aprovado");
     * } else {
     *     System.out.println("Recusado");
     * }
     */


    /*
     * 3. ESQUECER OS PARÊNTESES NA CONCATENAÇÃO
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * System.out.println("Situação: " + nota >= 7 ? "Aprovado" : "Reprovado");
     *
     * Correto:
     *
     * System.out.println(
     *         "Situação: " + (nota >= 7 ? "Aprovado" : "Reprovado")
     * );
     */


    /*
     * 4. MISTURAR TIPOS INCOMPATÍVEIS
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * String resultado = aprovado ? "Aprovado" : 0;
     *
     * Os dois valores precisam ser compatíveis com o tipo da
     * variável que recebe o resultado.
     */


    /*
     * 5. INVERTER OS VALORES
     * -------------------------------------------------------------
     * Exemplo:
     *
     * String situacao = idade >= 18 ? "Menor de idade" : "Maior de idade";
     *
     * O código compila, mas a regra está invertida.
     *
     * Lembre-se da ordem:
     *
     * condicao ? valorSeVerdadeiro : valorSeFalso
     *
     * O PRIMEIRO valor é usado quando a condição é TRUE.
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine um interruptor de luz com duas posições.
     *
     * Existe uma única pergunta:
     *
     * "O interruptor está ligado?"
     *
     * Se sim → a lâmpada acende.
     *
     * Se não → a lâmpada fica apagada.
     *
     * Não existe uma terceira posição.
     *
     *
     * O ternário funciona da mesma forma:
     *
     * - a condição é a posição do interruptor;
     *
     * - o valor antes do ":" é o resultado com o interruptor
     *   ligado;
     *
     * - o valor depois do ":" é o resultado com o interruptor
     *   desligado.
     *
     *
     * Se o seu problema tiver um "dimmer", com várias intensidades
     * de luz, o ternário deixa de ser a ferramenta adequada: é hora
     * de usar else if ou switch.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - PAR OU ÍMPAR
        // -------------------------------------------------

        int numero = 7;

        String tipoNumero = numero % 2 == 0 ? "Par" : "Ímpar";

        System.out.println("O número " + numero + " é " + tipoNumero);

        /*
         * Avaliação:
         *
         * 7 % 2 == 0 → false
         *
         * Como a condição é false, o valor escolhido é o que está
         * depois dos dois-pontos:
         *
         * "Ímpar"
         */


        // -------------------------------------------------
        // EXEMPLO 2 - MAIOR OU MENOR DE IDADE
        // -------------------------------------------------

        int idade = 20;

        String situacaoIdade =
                idade >= 18 ? "Maior de idade" : "Menor de idade";

        System.out.println("Situação: " + situacaoIdade);


        // -------------------------------------------------
        // EXEMPLO 3 - FRETE GRÁTIS
        // -------------------------------------------------

        double valorCompra = 250.0;

        double valorFrete = valorCompra >= 200.0 ? 0.0 : 25.0;

        System.out.println("Valor do frete: R$ " + valorFrete);

        /*
         * 250 >= 200 → true
         *
         * O valor escolhido é o primeiro:
         *
         * 0.0
         *
         * Os dois valores possíveis são double, compatíveis com a
         * variável valorFrete.
         */


        // -------------------------------------------------
        // EXEMPLO 4 - DESCONTO PARA CLIENTE PREMIUM
        // -------------------------------------------------

        boolean clientePremium = false;

        double percentualDesconto = clientePremium ? 0.15 : 0.05;

        System.out.println(
                "Desconto aplicado: " + (percentualDesconto * 100) + "%"
        );

        /*
         * Uma variável boolean pode ser usada diretamente como
         * condição, assim como no if.
         *
         * clientePremium → false
         *
         * Resultado:
         *
         * 0.05
         */


        // -------------------------------------------------
        // EXEMPLO 5 - TERNÁRIO DENTRO DA CONCATENAÇÃO
        // -------------------------------------------------

        boolean contaAtiva = true;

        System.out.println("Conta " + (contaAtiva ? "ativa" : "inativa"));

        /*
         * Os parênteses fazem o Java resolver o ternário antes da
         * concatenação.
         */


        // -------------------------------------------------
        // EXEMPLO 6 - SINGULAR OU PLURAL
        // -------------------------------------------------

        int quantidadeItens = 1;

        String palavraItem = quantidadeItens == 1 ? "item" : "itens";

        System.out.println(
                "Seu carrinho possui " + quantidadeItens + " " + palavraItem
        );

        /*
         * quantidadeItens == 1 → true
         *
         * Resultado:
         *
         * "Seu carrinho possui 1 item"
         *
         * Com 3 itens, o resultado seria:
         *
         * "Seu carrinho possui 3 itens"
         */


        // -------------------------------------------------
        // EXEMPLO 7 - MAIOR ENTRE DOIS NÚMEROS
        // -------------------------------------------------

        int primeiroValor = 42;
        int segundoValor = 57;

        int maiorValor =
                primeiroValor > segundoValor ? primeiroValor : segundoValor;

        System.out.println("Maior valor: " + maiorValor);

        /*
         * 42 > 57 → false
         *
         * Resultado:
         *
         * segundoValor → 57
         */


        // -------------------------------------------------
        // EXEMPLO 8 - CONDIÇÃO GUARDADA EM UMA VARIÁVEL
        // -------------------------------------------------

        int idadeVisitante = 25;
        boolean possuiIngresso = true;
        boolean visitanteBloqueado = false;

        boolean podeEntrar =
                idadeVisitante >= 18 && possuiIngresso && !visitanteBloqueado;

        String acessoEvento = podeEntrar ? "Acesso liberado" : "Acesso negado";

        System.out.println(acessoEvento);

        /*
         * A regra completa foi guardada em uma variável boolean com
         * nome claro: podeEntrar.
         *
         * Assim, o ternário continua curto e fácil de ler.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - SUBSTITUINDO UM IF / ELSE SIMPLES
        // -------------------------------------------------

        double notaFinal = 6.5;

        // Versão com if / else.
        String resultadoIfElse;

        if (notaFinal >= 7.0) {
            resultadoIfElse = "Aprovado";
        } else {
            resultadoIfElse = "Reprovado";
        }

        // Versão com ternário.
        String resultadoTernario = notaFinal >= 7.0 ? "Aprovado" : "Reprovado";

        System.out.println("Exemplo correto (if / else): " + resultadoIfElse);
        System.out.println("Exemplo correto (ternário): " + resultadoTernario);

        /*
         * As duas versões produzem:
         *
         * "Reprovado"
         *
         * O if / else apenas atribuía um valor à mesma variável,
         * então o ternário é uma substituição adequada.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - TERNÁRIOS ANINHADOS
        // -------------------------------------------------

        double notaAluno = 8.0;

        String conceitoAninhado = notaAluno >= 9.0 ? "A"
                : notaAluno >= 7.0 ? "B"
                : notaAluno >= 5.0 ? "C"
                : "D";

        System.out.println(
                "Exemplo incorreto (ternário aninhado): Conceito "
                        + conceitoAninhado
        );

        /*
         * O resultado está correto:
         *
         * "Conceito B"
         *
         * Porém, a expressão mistura três condições e quatro
         * resultados.
         *
         * Para entender a regra, é preciso separar mentalmente cada
         * ? e cada :.
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador.
         *
         * O problema está na LEGIBILIDADE: quem for manter esse
         * código terá mais dificuldade para entender e alterar a
         * regra.
         */


        // ✔ FORMA MAIS ADEQUADA PARA O CASO ANTERIOR

        String conceitoElseIf;

        if (notaAluno >= 9.0) {
            conceitoElseIf = "A";
        } else if (notaAluno >= 7.0) {
            conceitoElseIf = "B";
        } else if (notaAluno >= 5.0) {
            conceitoElseIf = "C";
        } else {
            conceitoElseIf = "D";
        }

        System.out.println(
                "Forma adequada (else if): Conceito " + conceitoElseIf
        );

        /*
         * O resultado é o mesmo:
         *
         * "Conceito B"
         *
         * Mas cada faixa de nota aparece em uma linha própria, como
         * vimos na aula de else if.
         *
         * Para mais de dois caminhos, else if é a escolha mais clara.
         */


        // -------------------------------------------------
        // ❌ EXEMPLOS QUE NÃO COMPILAM
        // -------------------------------------------------

        // idade >= 18 ? System.out.println("Maior")
        //         : System.out.println("Menor");
        // → "not a statement": o ternário precisa produzir um valor.

        // System.out.println("Idade: " + idade >= 18 ? "Maior" : "Menor");
        // → sem parênteses, o Java tenta comparar uma String com 18.

        // String situacao = idade >= 18 ? "Maior" : 10;
        // → os dois valores possíveis não são compatíveis com String.

        /*
         * As linhas acima estão comentadas de propósito.
         *
         * Se forem descomentadas, o programa NÃO compila.
         */


        // -------------------------------------------------
        // EXEMPLO 9 - CONTINUIDADE DO PROGRAMA
        // -------------------------------------------------

        double saldoConta = 300.0;
        double valorSaque = 450.0;

        String statusSaque = saldoConta >= valorSaque
                ? "Saque autorizado"
                : "Saldo insuficiente";

        System.out.println(statusSaque);
        System.out.println("Verificação de saque concluída");

        /*
         * 300 >= 450 → false
         *
         * Resultado:
         *
         * "Saldo insuficiente"
         *
         * Depois disso, o programa continua normalmente:
         *
         * "Verificação de saque concluída"
         */
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Reescreva o if / else abaixo utilizando o operador ternário:
     *
     * int temperatura = 31;
     *
     * String clima;
     *
     * if (temperatura >= 30) {
     *     clima = "Quente";
     * } else {
     *     clima = "Agradável";
     * }
     *
     * System.out.println(clima);
     *
     *
     * Antes de executar, responda:
     *
     * 1 → Qual é a condição do ternário?
     *
     * 2 → Qual valor deve ficar antes dos dois-pontos?
     *
     * 3 → Qual valor deve ficar depois dos dois-pontos?
     *
     * 4 → Qual será o resultado com temperatura = 31?
     *     E com temperatura = 22?
     *
     *
     * DESAFIO:
     *
     * Crie:
     *
     * int quantidadeMensagens = 5;
     *
     * Utilize um ternário para exibir:
     *
     * "Você tem 1 nova mensagem"
     *
     * quando a quantidade for 1, e:
     *
     * "Você tem 5 novas mensagens"
     *
     * para qualquer outra quantidade.
     *
     * Depois responda: por que NÃO seria adequado usar ternário para
     * exibir também a mensagem "Você não tem mensagens" quando a
     * quantidade for 0?
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * O nome oficial do operador ternário na especificação do Java
     * é "conditional operator" (operador condicional).
     *
     * Ele é chamado de ternário porque é o único operador da
     * linguagem com três operandos.
     *
     * Para comparação:
     *
     * - operadores unários trabalham com um operando: !ativo
     *
     * - operadores binários trabalham com dois operandos: a + b
     *
     * - o operador ternário trabalha com três operandos:
     *   condicao ? valor1 : valor2
     *
     *
     * O mesmo operador, com a mesma sintaxe, existe em várias
     * outras linguagens, como C, C++, C# e JavaScript.
     *
     * Em Python, a ideia é a mesma, mas a sintaxe é diferente:
     *
     * tipo = "Par" if numero % 2 == 0 else "Ímpar"
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * O operador ternário escolhe entre dois valores a partir de uma
     * condição.
     *
     * Estrutura:
     *
     * condicao ? valorSeVerdadeiro : valorSeFalso
     *
     *
     * O Java:
     *
     * - avalia a condição;
     *
     * - usa o primeiro valor quando ela é true;
     *
     * - usa o segundo valor quando ela é false.
     *
     *
     * O ternário é uma EXPRESSÃO: ele produz um valor, que deve ser
     * guardado em uma variável ou usado em outra expressão.
     *
     * Por isso:
     *
     * - não executa blocos de instruções;
     *
     * - os dois valores precisam ser compatíveis;
     *
     * - dentro de concatenações, deve ficar entre parênteses.
     *
     *
     * Escolhendo a estrutura:
     *
     * ESCOLHER UM ENTRE DOIS VALORES → ternário
     *
     * EXECUTAR UM ENTRE DOIS BLOCOS  → if / else
     *
     * TRÊS OU MAIS CAMINHOS          → else if ou switch
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - Equality, Relational, and Conditional
     *   Operators:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/op2.html
     *
     * - Java Language Specification - Conditional Operator ? :
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.25
     */
}
