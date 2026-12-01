package a01_logica_de_programacao;
/**
 * A26 - Escopo de Variáveis
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A26
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Variáveis, if / else, while, do while, for
 * @proximos       Funções
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A26_EscopoDeVariaveis {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * Escopo é a REGIÃO do código em que uma variável existe e pode
     * ser utilizada.
     *
     * Toda variável "nasce" no ponto em que é declarada e "morre"
     * quando o bloco onde ela foi declarada termina.
     *
     * Fora dessa região, para o Java, a variável simplesmente não
     * existe.
     *
     *
     * Exemplo:
     *
     * int idade = 20;
     *
     * if (idade >= 18) {
     *     String mensagem = "Maior de idade";
     *     System.out.println(mensagem);
     * }
     *
     * System.out.println(mensagem);
     *
     * A última linha gera ERRO DE COMPILAÇÃO.
     *
     * A variável mensagem foi declarada DENTRO das chaves do if, e
     * deixou de existir quando o if terminou.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * Em Java, as CHAVES { } delimitam blocos de código.
     *
     * Cada bloco cria uma nova região de escopo.
     *
     * A regra é:
     *
     * 1. uma variável existe a partir da linha em que é declarada;
     *
     * 2. ela existe até o fechamento da chave } do bloco onde foi
     *    declarada;
     *
     * 3. ela pode ser usada nos blocos INTERNOS a esse bloco;
     *
     * 4. ela NÃO pode ser usada fora desse bloco.
     *
     *
     * Visualmente:
     *
     * public static void main(String[] args) {     ← bloco do main
     *
     *     int total = 0;                           ← existe no main
     *
     *     for (int i = 1; i <= 3; i++) {           ← bloco do for
     *
     *         int dobro = i * 2;                   ← existe no for
     *
     *         total = total + dobro;               ← total é visível
     *
     *     }                                        ← dobro e i morrem
     *
     *     System.out.println(total);               ← total ainda vive
     *
     * }                                            ← total morre
     *
     *
     * De DENTRO, enxergamos o que está FORA.
     *
     * De FORA, NÃO enxergamos o que está DENTRO.
     */


    /*
     * OS PRINCIPAIS ESCOPOS QUE CONHECEMOS ATÉ AGORA
     * -------------------------------------------------------------
     *
     * 1. ESCOPO DO MÉTODO
     *
     * Variáveis declaradas diretamente no main existem em todo o
     * main, a partir da linha da declaração.
     *
     *
     * 2. ESCOPO DE UM IF / ELSE
     *
     * Variáveis declaradas dentro das chaves de um if existem
     * apenas naquele if.
     *
     * Uma variável declarada no if NÃO existe no else, e vice-versa.
     *
     *
     * 3. ESCOPO DE UM LAÇO
     *
     * Variáveis declaradas dentro do bloco de um while, do while ou
     * for existem apenas durante UMA iteração.
     *
     * A cada nova iteração, elas são criadas novamente.
     *
     *
     * 4. ESCOPO DA VARIÁVEL DE CONTROLE DO FOR
     *
     * A variável declarada na inicialização do for:
     *
     * for (int i = 1; i <= 5; i++)
     *
     * existe durante todo o for, mas não depois dele.
     */


    /*
     * VARIÁVEIS DENTRO DE LAÇOS SÃO RECRIADAS
     * -------------------------------------------------------------
     * Uma variável declarada dentro do bloco de um laço é criada
     * NOVAMENTE a cada iteração.
     *
     * Exemplo:
     *
     * for (int dia = 1; dia <= 3; dia++) {
     *     int vendasDoDia = 0;
     *     vendasDoDia = vendasDoDia + 100;
     *     System.out.println(vendasDoDia);
     * }
     *
     * Resultado:
     *
     * 100
     * 100
     * 100
     *
     * Em cada iteração, vendasDoDia começa em 0 de novo.
     *
     *
     * Por isso, ACUMULADORES precisam ser declarados ANTES do laço,
     * como vimos na aula de Estruturas de Repetição.
     */


    /*
     * VARIÁVEIS DE MÉTODOS DIFERENTES
     * -------------------------------------------------------------
     * O main também é um bloco: o bloco de um MÉTODO.
     *
     * Na próxima aula (Funções), vamos criar outros métodos além do
     * main.
     *
     * Por enquanto, basta saber que cada método possui o seu próprio
     * escopo:
     *
     * static void exibirBoasVindas() {
     *     String saudacao = "Bem-vindo!";
     * }
     *
     * public static void main(String[] args) {
     *     System.out.println(saudacao);
     * }
     *
     * Erro de compilação: cannot find symbol.
     *
     * A variável saudacao pertence ao método exibirBoasVindas e não
     * existe dentro do main.
     *
     * Variáveis declaradas dentro de um método são chamadas de
     * VARIÁVEIS LOCAIS.
     */


    /*
     * NÃO É PERMITIDO REPETIR O NOME EM UM BLOCO INTERNO
     * -------------------------------------------------------------
     * Enquanto uma variável estiver viva, não é possível declarar
     * outra com o MESMO nome em um bloco interno.
     *
     * Exemplo que não compila:
     *
     * int total = 10;
     *
     * if (total > 5) {
     *     int total = 20;
     * }
     *
     * O compilador apresenta um erro semelhante a:
     *
     * variable total is already defined in method main(String[])
     *
     *
     * Porém, blocos IRMÃOS (um depois do outro, sem um estar dentro
     * do outro) podem usar o mesmo nome:
     *
     * for (int i = 1; i <= 3; i++) { ... }
     *
     * for (int i = 1; i <= 5; i++) { ... }
     *
     * Quando o segundo for começa, o i do primeiro já deixou de
     * existir.
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Imagine um programa com milhares de linhas em que TODAS as
     * variáveis pudessem ser acessadas de qualquer lugar.
     *
     * - qualquer parte do código poderia alterar qualquer valor;
     *
     * - seria difícil descobrir quem alterou uma variável;
     *
     * - nomes como contador, total ou i entrariam em conflito o
     *   tempo todo;
     *
     * - a memória ficaria ocupada por variáveis que já não são
     *   necessárias.
     *
     *
     * O escopo existe para:
     *
     * - LIMITAR onde cada variável pode ser usada e alterada;
     *
     * - EVITAR conflitos de nomes entre partes diferentes do
     *   programa;
     *
     * - LIBERAR espaço de memória quando a variável não é mais
     *   necessária;
     *
     * - deixar claro, para quem lê o código, onde cada informação
     *   é utilizada.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * O escopo está presente em TODA declaração de variável.
     *
     * A decisão que tomamos é ONDE declarar cada variável:
     *
     * - se ela só é usada dentro de um if ou de um laço, declare-a
     *   DENTRO desse bloco;
     *
     * - se ela precisa ser usada DEPOIS do bloco, declare-a ANTES
     *   do bloco;
     *
     * - se ela acumula valores entre iterações, declare-a ANTES do
     *   laço;
     *
     * - se ela é recalculada do zero em cada iteração, declare-a
     *   DENTRO do laço.
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     * Evite declarar variáveis com escopo MAIOR do que o necessário.
     *
     * Exemplo:
     *
     * int dobro;
     *
     * for (int i = 1; i <= 3; i++) {
     *     dobro = i * 2;
     *     System.out.println(dobro);
     * }
     *
     * dobro só é usado dentro do for, mas foi declarado fora.
     *
     * Ela continua existindo depois do laço, sem nenhum motivo, e
     * poderia ser usada por engano mais adiante.
     *
     *
     * Também evite declarar DENTRO de um bloco uma variável cujo
     * valor precisa sobreviver a ele, como acumuladores e flags.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Evita que variáveis sejam alteradas por partes do código
     *   que não deveriam acessá-las.
     * - Permite reutilizar nomes em blocos diferentes.
     * - Libera memória quando as variáveis deixam de ser
     *   necessárias.
     * - Deixa claro onde cada informação é utilizada.
     * - Faz o compilador encontrar erros de uso indevido.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - Exige atenção ao decidir onde declarar cada variável.
     * - Declarar no lugar errado gera erro de compilação ou valores
     *   reiniciados.
     * - Iniciantes podem estranhar que uma variável "desapareça"
     *   depois de um bloco.
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. DECLARE A VARIÁVEL NO MENOR ESCOPO POSSÍVEL
     *
     * Quanto menor a região em que ela existe, menor a chance de
     * ser usada ou alterada por engano.
     *
     *
     * 2. DECLARE PRÓXIMO DE ONDE A VARIÁVEL É USADA
     *
     * Evite declarar todas as variáveis no início do main.
     *
     *
     * 3. DECLARE ANTES DO BLOCO O QUE PRECISA SOBREVIVER A ELE
     *
     * Acumuladores, contadores, flags e resultados que serão
     * exibidos depois do bloco.
     *
     *
     * 4. INICIALIZE AS VARIÁVEIS DECLARADAS ANTES DE UM IF
     *
     * Exemplo:
     *
     * String categoria = "Comum";
     *
     * if (pontos >= 1000) {
     *     categoria = "Premium";
     * }
     *
     * Assim a variável sempre tem um valor, aconteça o que
     * acontecer no if.
     *
     *
     * 5. NÃO REUTILIZE UMA VARIÁVEL PARA FINALIDADES DIFERENTES
     *
     * Se a informação é outra, crie outra variável, com um nome que
     * explique o seu significado.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. USAR UMA VARIÁVEL FORA DO BLOCO ONDE FOI DECLARADA
     *
     * Exemplo:
     *
     * for (int parcela = 1; parcela <= 3; parcela++) {
     *     double valorParcela = 150.0;
     * }
     *
     * System.out.println(valorParcela);
     *
     * O compilador apresenta um erro semelhante a:
     *
     * cannot find symbol
     *   symbol: variable valorParcela
     *
     * valorParcela só existia dentro do for.
     *
     * Correção: declarar a variável ANTES do for, se ela realmente
     * precisa ser usada depois.
     */


    /*
     * 2. USAR A VARIÁVEL DE CONTROLE DO FOR DEPOIS DO LAÇO
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * for (int i = 1; i <= 5; i++) {
     *     ...
     * }
     *
     * System.out.println("Último valor: " + i);
     *
     * Resultado: cannot find symbol.
     *
     * Se o valor final for necessário, declare a variável antes:
     *
     * int i;
     *
     * for (i = 1; i <= 5; i++) {
     *     ...
     * }
     *
     * System.out.println("Último valor: " + i);
     */


    /*
     * 3. DECLARAR UM ACUMULADOR DENTRO DO LAÇO
     * -------------------------------------------------------------
     * Exemplo:
     *
     * for (int dia = 1; dia <= 3; dia++) {
     *     double total = 0.0;
     *     total = total + 100.0;
     * }
     *
     * O código compila, mas:
     *
     * - total volta a 0.0 em cada iteração;
     *
     * - total não existe depois do laço.
     *
     * O problema é de LÓGICA e de ESCOPO ao mesmo tempo.
     */


    /*
     * 4. DECLARAR UMA VARIÁVEL COM O MESMO NOME EM UM BLOCO INTERNO
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * int quantidade = 5;
     *
     * while (quantidade > 0) {
     *     int quantidade = 3;
     *     ...
     * }
     *
     * Resultado:
     *
     * variable quantidade is already defined
     */


    /*
     * 5. DECLARAR SEM VALOR E ATRIBUIR APENAS DENTRO DE UM IF
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * String categoria;
     *
     * if (pontos >= 1000) {
     *     categoria = "Premium";
     * }
     *
     * System.out.println(categoria);
     *
     * O compilador apresenta um erro semelhante a:
     *
     * variable categoria might not have been initialized
     *
     * Se a condição for false, categoria nunca recebe um valor.
     *
     * Correção: inicializar a variável na declaração ou atribuir um
     * valor também no else.
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine um prédio comercial.
     *
     * - O prédio inteiro é o MÉTODO.
     *
     * - Cada andar é um BLOCO (um if, um laço).
     *
     * - Cada sala dentro de um andar é um BLOCO INTERNO.
     *
     *
     * Um aviso colado na portaria (escopo do método) pode ser visto
     * por todos que entram no prédio, inclusive por quem está em
     * qualquer andar ou sala.
     *
     * Um aviso colado dentro de uma sala (escopo de um bloco
     * interno) só pode ser visto por quem está naquela sala.
     *
     * Quem está na portaria não consegue ler o aviso de dentro da
     * sala.
     *
     *
     * E quando a reunião na sala termina?
     *
     * O aviso é retirado da parede. Ele deixou de existir junto com
     * o bloco.
     *
     *
     * Por isso:
     *
     * DE DENTRO, ENXERGAMOS O QUE ESTÁ FORA.
     *
     * DE FORA, NÃO ENXERGAMOS O QUE ESTÁ DENTRO.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - ESCOPO DO MÉTODO
        // -------------------------------------------------

        String nomeLoja = "Loja Centro";

        System.out.println("Loja: " + nomeLoja);

        /*
         * nomeLoja foi declarada diretamente no main.
         *
         * Ela pode ser usada em qualquer linha do main a partir
         * daqui, inclusive dentro de ifs e laços.
         */


        // -------------------------------------------------
        // EXEMPLO 2 - VARIÁVEL DENTRO DE UM IF
        // -------------------------------------------------

        int pontosCliente = 1200;

        if (pontosCliente >= 1000) {
            String beneficio = "Frete grátis";

            System.out.println(nomeLoja + " | Benefício: " + beneficio);
        }

        // System.out.println(beneficio);
        // → cannot find symbol: beneficio só existe dentro do if.

        /*
         * Dentro do if, conseguimos usar nomeLoja, que foi declarada
         * FORA dele.
         *
         * De dentro, enxergamos o que está fora.
         *
         * Já beneficio não pode ser usada depois do if.
         *
         * De fora, não enxergamos o que está dentro.
         */


        // -------------------------------------------------
        // EXEMPLO 3 - VARIÁVEL QUE PRECISA SOBREVIVER AO IF
        // -------------------------------------------------

        String categoriaCliente = "Comum";

        if (pontosCliente >= 1000) {
            categoriaCliente = "Premium";
        }

        System.out.println("Categoria do cliente: " + categoriaCliente);

        /*
         * categoriaCliente foi declarada ANTES do if, com um valor
         * inicial.
         *
         * O if apenas altera o valor.
         *
         * Assim, ela pode ser usada depois do if.
         */


        // -------------------------------------------------
        // EXEMPLO 4 - VARIÁVEL DENTRO DE UM FOR
        // -------------------------------------------------

        double valorTotalPedido = 0.0;

        for (int item = 1; item <= 3; item++) {
            double precoItem = 25.0 * item;

            valorTotalPedido = valorTotalPedido + precoItem;

            System.out.println("Item " + item + ": R$ " + precoItem);
        }

        System.out.println("Total do pedido: R$ " + valorTotalPedido);

        // System.out.println(precoItem);
        // → cannot find symbol: precoItem só existe dentro do for.

        // System.out.println(item);
        // → cannot find symbol: item só existe dentro do for.

        /*
         * precoItem é recalculada em cada iteração, então foi
         * declarada DENTRO do for.
         *
         * valorTotalPedido acumula valores entre as iterações e é
         * usada depois do laço, então foi declarada ANTES do for.
         */


        // -------------------------------------------------
        // EXEMPLO 5 - VARIÁVEL RECRIADA A CADA ITERAÇÃO
        // -------------------------------------------------

        for (int dia = 1; dia <= 3; dia++) {
            int atendimentosDoDia = 0;

            atendimentosDoDia = atendimentosDoDia + 10;

            System.out.println(
                    "Dia " + dia + ": " + atendimentosDoDia + " atendimentos"
            );
        }

        /*
         * O resultado é 10 em todos os dias.
         *
         * atendimentosDoDia é criada novamente, com valor 0, em cada
         * iteração.
         *
         * Aqui isso é o comportamento desejado: cada dia começa a
         * contagem do zero.
         */


        // -------------------------------------------------
        // EXEMPLO 6 - BLOCOS IRMÃOS COM O MESMO NOME
        // -------------------------------------------------

        for (int i = 1; i <= 2; i++) {
            System.out.println("Primeiro laço, i = " + i);
        }

        for (int i = 1; i <= 2; i++) {
            System.out.println("Segundo laço, i = " + i);
        }

        /*
         * Os dois for declaram uma variável chamada i.
         *
         * Isso é permitido porque os blocos são IRMÃOS: quando o
         * segundo for começa, o i do primeiro já deixou de existir.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - CADA VARIÁVEL NO ESCOPO ADEQUADO
        // -------------------------------------------------

        int totalAprovados = 0;
        boolean existeReprovado = false;

        for (int aluno = 1; aluno <= 4; aluno++) {
            double notaAluno = 5.0 + aluno;

            if (notaAluno >= 7.0) {
                totalAprovados++;
            } else {
                existeReprovado = true;
            }
        }

        System.out.println(
                "Exemplo correto: alunos aprovados = " + totalAprovados
        );
        System.out.println(
                "Exemplo correto: existe reprovado? " + existeReprovado
        );

        /*
         * notaAluno       → usada só em cada iteração → dentro do for
         *
         * totalAprovados  → acumula e é usada depois → antes do for
         *
         * existeReprovado → flag usada depois        → antes do for
         *
         * Notas: 6.0, 7.0, 8.0, 9.0
         *
         * Aprovados: 3
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - ACUMULADOR NO ESCOPO ERRADO
        // -------------------------------------------------

        for (int semana = 1; semana <= 4; semana++) {
            double faturamentoAcumulado = 0.0;

            faturamentoAcumulado = faturamentoAcumulado + 2000.0;

            System.out.println(
                    "Exemplo incorreto: semana " + semana + ", acumulado R$ "
                            + faturamentoAcumulado
            );
        }

        /*
         * O objetivo era acumular o faturamento do mês:
         *
         * 2000 → 4000 → 6000 → 8000
         *
         * O resultado foi R$ 2000.0 em todas as semanas.
         *
         * Por quê?
         *
         * faturamentoAcumulado foi declarada DENTRO do for.
         *
         * Em cada iteração, ela é criada novamente com 0.0.
         *
         * Além disso, depois do laço, o valor não poderia ser usado:
         *
         * System.out.println(faturamentoAcumulado);
         *
         * → cannot find symbol
         *
         * IMPORTANTE:
         *
         * O código dentro do laço é válido para o compilador.
         *
         * O erro está no ESCOPO escolhido para a variável.
         */


        // ✔ FORMA ADEQUADA PARA O CASO ANTERIOR

        double faturamentoMes = 0.0;

        for (int semana = 1; semana <= 4; semana++) {
            faturamentoMes = faturamentoMes + 2000.0;

            System.out.println(
                    "Forma adequada: semana " + semana + ", acumulado R$ "
                            + faturamentoMes
            );
        }

        System.out.println(
                "Forma adequada: faturamento do mês = R$ " + faturamentoMes
        );

        /*
         * Declarada ANTES do for, a variável sobrevive entre as
         * iterações e continua existindo depois do laço.
         */


        // -------------------------------------------------
        // ❌ EXEMPLOS QUE NÃO COMPILAM
        // -------------------------------------------------

        // for (int parcela = 1; parcela <= 3; parcela++) {
        //     double valorParcela = 150.0;
        // }
        // System.out.println(valorParcela);
        // → cannot find symbol: valorParcela só existia dentro do for.

        // int quantidade = 5;
        // if (quantidade > 0) { int quantidade = 3; }
        // → variable quantidade is already defined.

        // String nivel;
        // if (pontosCliente >= 5000) { nivel = "Ouro"; }
        // System.out.println(nivel);
        // → variable nivel might not have been initialized.

        /*
         * As linhas acima estão comentadas de propósito.
         *
         * Se forem descomentadas, o programa NÃO compila.
         */


        // -------------------------------------------------
        // EXEMPLO 7 - O FIM DO ESCOPO DO MAIN
        // -------------------------------------------------

        System.out.println("Fim do programa da " + nomeLoja);

        /*
         * nomeLoja foi declarada no início do main e ainda existe
         * aqui.
         *
         * Quando o main termina, todas as variáveis declaradas nele
         * deixam de existir.
         */
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * O código abaixo NÃO compila. Encontre e corrija os erros de
     * escopo.
     *
     * public static void main(String[] args) {
     *
     *     for (int produto = 1; produto <= 5; produto++) {
     *         int estoqueTotal = 0;
     *         estoqueTotal = estoqueTotal + 10;
     *     }
     *
     *     System.out.println("Estoque total: " + estoqueTotal);
     *
     *     if (estoqueTotal > 30) {
     *         String situacao = "Estoque alto";
     *     }
     *
     *     System.out.println(situacao);
     * }
     *
     *
     * Antes de corrigir, responda:
     *
     * 1 → Em quais linhas acontece o erro "cannot find symbol"?
     *
     * 2 → Onde estoqueTotal deveria ser declarada? Por quê?
     *
     * 3 → Mesmo se compilasse, qual seria o problema de lógica de
     *     estoqueTotal dentro do for?
     *
     * 4 → Como declarar situacao para que ela sempre tenha um valor
     *     ao ser exibida?
     *
     *
     * DESAFIO:
     *
     * Depois de corrigir, o programa deve exibir:
     *
     * Estoque total: 50
     * Estoque alto
     *
     * Em seguida, altere o limite para 60 e garanta que o programa
     * exiba uma situação também quando o estoque NÃO for alto.
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * As variáveis locais (declaradas dentro de métodos) NÃO
     * recebem um valor padrão automaticamente.
     *
     * Por isso o compilador exige que elas recebam um valor antes
     * de serem usadas (variable might not have been initialized).
     *
     * Já as variáveis declaradas diretamente na classe, fora de
     * qualquer método, chamadas de ATRIBUTOS, recebem valores
     * padrão: 0 para números, false para boolean e null para
     * objetos.
     *
     * Os atributos serão estudados no módulo de Programação
     * Orientada a Objetos.
     *
     *
     * Outra curiosidade: um bloco de chaves pode existir sozinho,
     * sem if ou laço:
     *
     * {
     *     int temporario = 5;
     * }
     *
     * Ele também cria um escopo próprio, mas é raro na prática.
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * Escopo é a região do código em que uma variável existe.
     *
     * As chaves { } delimitam os blocos, e cada bloco cria um
     * escopo.
     *
     *
     * Uma variável:
     *
     * - existe a partir da linha em que é declarada;
     *
     * - deixa de existir no fechamento do bloco onde foi declarada;
     *
     * - pode ser usada nos blocos internos;
     *
     * - não pode ser usada fora do seu bloco.
     *
     *
     * Usar uma variável fora do seu escopo gera:
     *
     * cannot find symbol
     *
     *
     * Variáveis declaradas dentro de laços são recriadas a cada
     * iteração.
     *
     * Acumuladores, contadores e flags devem ser declarados ANTES
     * do laço.
     *
     *
     * Boa prática principal:
     *
     * DECLARE CADA VARIÁVEL NO MENOR ESCOPO POSSÍVEL.
     *
     *
     * Portanto:
     *
     * DE DENTRO, ENXERGAMOS O QUE ESTÁ FORA.
     *
     * DE FORA, NÃO ENXERGAMOS O QUE ESTÁ DENTRO.
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - Variables:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/variables.html
     *
     * - Java Language Specification - Scope of a Declaration:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-6.html#jls-6.3
     *
     * - Java Language Specification - Definite Assignment:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-16.html
     */
}
