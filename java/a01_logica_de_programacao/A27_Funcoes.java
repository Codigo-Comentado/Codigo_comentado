package a01_logica_de_programacao;
/**
 * A27 - Funções
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A27
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Variáveis, Estruturas Condicionais,
 *                 Estruturas de Repetição, Escopo de Variáveis
 * @proximos       Parâmetros, Retorno de Funções
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A27_Funcoes {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * Uma função é um BLOCO DE INSTRUÇÕES com um NOME.
     *
     * Depois de criada, ela pode ser executada sempre que
     * precisarmos, bastando escrever o seu nome.
     *
     * Em Java, as funções são chamadas de MÉTODOS.
     *
     *
     * Já conhecemos um método desde a primeira aula:
     *
     * public static void main(String[] args) {
     *     ...
     * }
     *
     * O main é o método por onde o programa começa.
     *
     * Nesta aula, vamos criar os NOSSOS PRÓPRIOS métodos.
     *
     *
     * Exemplo:
     *
     * static void exibirBoasVindas() {
     *     System.out.println("Bem-vindo ao sistema!");
     *     System.out.println("Escolha uma opção no menu.");
     * }
     *
     * E para executá-lo:
     *
     * exibirBoasVindas();
     *
     * As duas mensagens são exibidas sempre que essa linha é
     * executada.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * Trabalhar com funções envolve dois momentos:
     *
     *
     * 1. DECLARAÇÃO (criar a função)
     *
     * static void nomeDaFuncao() {
     *     // Instruções da função.
     * }
     *
     * A declaração apenas ENSINA ao Java o que a função faz.
     *
     * Declarar uma função NÃO executa as suas instruções.
     *
     *
     * 2. CHAMADA (executar a função)
     *
     * nomeDaFuncao();
     *
     * A chamada é o que faz as instruções serem executadas.
     *
     *
     * Quando o Java encontra uma chamada:
     *
     * 1. pausa o ponto atual do programa;
     *
     * 2. "salta" para dentro da função;
     *
     * 3. executa todas as instruções da função, de cima para baixo;
     *
     * 4. ao chegar no fim da função, VOLTA para a linha seguinte à
     *    chamada;
     *
     * 5. continua o programa normalmente.
     */


    /*
     * AS PARTES DA DECLARAÇÃO
     * -------------------------------------------------------------
     *
     * static void exibirBoasVindas() {
     *     ...
     * }
     *
     *
     * static
     *
     * → permite que a função seja chamada diretamente pelo main,
     *   sem criar objetos.
     *
     * → o significado completo de static será estudado no módulo de
     *   Recursos da Linguagem, em Modificador static.
     *
     * → por enquanto: todas as nossas funções terão static, assim
     *   como o main.
     *
     *
     * void
     *
     * → indica que a função NÃO devolve nenhum valor: ela apenas
     *   executa instruções.
     *
     * → funções que devolvem valores serão estudadas na aula de
     *   Retorno de Funções.
     *
     *
     * exibirBoasVindas
     *
     * → o NOME da função.
     *
     *
     * ()
     *
     * → os parênteses guardam os PARÂMETROS da função.
     *
     * → nesta aula, eles ficarão vazios.
     *
     * → parâmetros são o tema da próxima aula.
     *
     *
     * { }
     *
     * → o CORPO da função: as instruções que ela executa.
     */


    /*
     * ONDE A FUNÇÃO É DECLARADA?
     * -------------------------------------------------------------
     * A função é declarada DENTRO da classe, mas FORA do main.
     *
     * public class A27_Funcoes {
     *
     *     public static void main(String[] args) {
     *         exibirBoasVindas();
     *     }
     *
     *     static void exibirBoasVindas() {
     *         System.out.println("Bem-vindo!");
     *     }
     * }
     *
     * O main e exibirBoasVindas são "vizinhos" dentro da classe.
     *
     *
     * A ordem em que as funções aparecem na classe não importa: o
     * main pode chamar uma função declarada acima ou abaixo dele.
     *
     * O que determina a ordem de EXECUÇÃO é a ordem das CHAMADAS.
     *
     *
     * Não é permitido declarar uma função DENTRO de outra:
     *
     * public static void main(String[] args) {
     *     static void exibirMenu() { ... }
     * }
     *
     * Isso gera ERRO DE COMPILAÇÃO.
     */


    /*
     * FLUXO DE EXECUÇÃO
     * -------------------------------------------------------------
     *
     *   main                         exibirBoasVindas()
     *   -----                        ------------------
     *
     *   instrução 1
     *        |
     *        v
     *   exibirBoasVindas(); ------>  instrução A
     *                                     |
     *                                     v
     *                                instrução B
     *                                     |
     *        +--------------------------- +
     *        |       (fim da função: volta)
     *        v
     *   instrução 2
     *        |
     *        v
     *   exibirBoasVindas(); ------>  instrução A
     *                                     |
     *                                     v
     *                                instrução B
     *                                     |
     *        +----------------------------+
     *        v
     *   instrução 3
     *
     * A mesma função foi executada duas vezes, a partir de dois
     * pontos diferentes do main.
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Imagine um sistema que exibe o mesmo cabeçalho em 10 telas
     * diferentes:
     *
     * System.out.println("==============================");
     * System.out.println("      LOJA CÓDIGO COMENTADO   ");
     * System.out.println("==============================");
     *
     * Sem funções, essas três linhas seriam copiadas 10 vezes.
     *
     * Agora imagine que o nome da loja mudou.
     *
     * Seria preciso encontrar e alterar as 10 cópias, e é fácil
     * esquecer alguma.
     *
     *
     * Com uma função:
     *
     * - o cabeçalho é escrito UMA vez;
     *
     * - é chamado quantas vezes for necessário;
     *
     * - uma alteração na função vale para TODAS as chamadas.
     *
     *
     * As funções existem para:
     *
     * - EVITAR REPETIÇÃO de código;
     *
     * - ORGANIZAR o programa em partes com nomes claros;
     *
     * - FACILITAR A MANUTENÇÃO: corrigir em um lugar só;
     *
     * - deixar o main mais fácil de ler, como uma sequência de
     *   etapas.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Crie uma função quando:
     *
     * - o mesmo bloco de código aparece em mais de um lugar;
     *
     * - um trecho do programa representa uma TAREFA com um nome
     *   claro (exibir menu, imprimir recibo, mostrar cabeçalho);
     *
     * - o main está ficando longo e difícil de acompanhar;
     *
     * - você quer separar as etapas do programa.
     *
     *
     * É muito comum criar funções para:
     *
     * - exibir menus e cabeçalhos;
     * - imprimir separadores e rodapés;
     * - mostrar mensagens padronizadas;
     * - executar etapas de um processo.
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     *
     * 1. PARA UMA ÚNICA LINHA USADA UMA ÚNICA VEZ
     *
     * Criar uma função para algo muito simples, usado em um único
     * lugar, pode deixar o código mais fragmentado sem benefício.
     *
     *
     * 2. FUNÇÕES QUE FAZEM COISAS DEMAIS
     *
     * Uma função chamada exibirMenu que também calcula valores,
     * lê dados e grava resultados está fazendo mais do que o nome
     * promete.
     *
     * Prefira funções pequenas, cada uma com uma tarefa.
     *
     *
     * 3. NOMES QUE NÃO EXPLICAM A TAREFA
     *
     * Se não é possível dar um nome claro à função, talvez ela
     * esteja misturando responsabilidades.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Evitam duplicação de código.
     * - Uma alteração na função vale para todas as chamadas.
     * - Dão nomes às tarefas do programa.
     * - Deixam o main mais curto e legível.
     * - Facilitam encontrar e corrigir erros.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - Exigem pensar na divisão do programa em tarefas.
     * - Muitas funções minúsculas podem fragmentar demais o código.
     * - Nomes ruins escondem o que a função realmente faz.
     * - Sem parâmetros, a função sempre faz exatamente a mesma
     *   coisa (limitação resolvida na próxima aula).
     */


    /*
     * NOMES DE FUNÇÕES
     * -------------------------------------------------------------
     * Funções representam AÇÕES. Por isso, seus nomes normalmente
     * começam com um VERBO:
     *
     * exibirMenu
     * imprimirRecibo
     * mostrarCabecalho
     * registrarAcesso
     * limparTela
     *
     *
     * Em Java, os nomes de métodos seguem o padrão camelCase, o
     * mesmo das variáveis:
     *
     * ✔ exibirMenuPrincipal
     *
     * ❌ ExibirMenuPrincipal
     * ❌ exibir_menu_principal
     *
     *
     * Evite nomes genéricos:
     *
     * ❌ funcao1, metodo, fazer, teste, aux
     *
     * Quem lê:
     *
     * exibirRodape();
     *
     * sabe o que vai acontecer sem precisar abrir a função.
     */


    /*
     * ESCOPO DENTRO DAS FUNÇÕES
     * -------------------------------------------------------------
     * Como vimos na aula de Escopo de Variáveis, cada método possui
     * o seu próprio escopo.
     *
     * Uma variável declarada dentro de uma função existe apenas
     * dentro dela.
     *
     * static void exibirPromocao() {
     *     String produto = "Fone Bluetooth";
     *     System.out.println("Promoção: " + produto);
     * }
     *
     * O main NÃO consegue acessar a variável produto.
     *
     * E a função NÃO consegue acessar as variáveis do main.
     *
     *
     * Então, como enviar informações do main para uma função?
     *
     * Usando PARÂMETROS, o tema da próxima aula.
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. DÊ NOMES COM VERBOS QUE DESCREVAM A TAREFA
     *
     * exibirMenu, imprimirRecibo, mostrarCabecalho.
     *
     *
     * 2. UMA FUNÇÃO, UMA TAREFA
     *
     * Se for difícil escolher um nome sem usar "e" (exibirMenuE
     * CalcularTotal), a função provavelmente deveria ser dividida.
     *
     *
     * 3. MANTENHA AS FUNÇÕES CURTAS
     *
     * Funções pequenas são mais fáceis de entender, testar e
     * reutilizar.
     *
     *
     * 4. USE O MAIN COMO UM ROTEIRO
     *
     * Um main com chamadas bem nomeadas pode ser lido como uma
     * lista de etapas:
     *
     * exibirCabecalho();
     * exibirMenu();
     * exibirRodape();
     *
     *
     * 5. ORGANIZE AS FUNÇÕES DE FORMA PREVISÍVEL
     *
     * Uma convenção comum é deixar o main primeiro e as funções
     * auxiliares logo abaixo dele.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. DECLARAR A FUNÇÃO E NUNCA CHAMÁ-LA
     *
     * Exemplo:
     *
     * static void exibirAvisoManutencao() {
     *     System.out.println("Sistema em manutenção às 23h");
     * }
     *
     * Se nenhuma linha do programa executar:
     *
     * exibirAvisoManutencao();
     *
     * a mensagem NUNCA será exibida.
     *
     * O código compila e executa sem erros.
     *
     * O problema é de LÓGICA: declarar não é executar.
     */


    /*
     * 2. ESQUECER OS PARÊNTESES NA CHAMADA
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * exibirMenu;
     *
     * Os parênteses fazem parte da chamada:
     *
     * exibirMenu();
     *
     * Mesmo sem parâmetros, eles são obrigatórios.
     */


    /*
     * 3. ERRAR O NOME NA CHAMADA
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * static void exibirMenu() { ... }
     *
     * ExibirMenu();
     *
     * O compilador apresenta um erro semelhante a:
     *
     * cannot find symbol
     *
     * Java diferencia maiúsculas de minúsculas: exibirMenu e
     * ExibirMenu são nomes diferentes.
     */


    /*
     * 4. ESQUECER O STATIC
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * void exibirMenu() { ... }
     *
     * public static void main(String[] args) {
     *     exibirMenu();
     * }
     *
     * O compilador apresenta um erro semelhante a:
     *
     * non-static method exibirMenu() cannot be referenced from a
     * static context
     *
     * Por enquanto, todas as funções chamadas diretamente pelo main
     * devem ter static.
     */


    /*
     * 5. DECLARAR UMA FUNÇÃO DENTRO DO MAIN
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * public static void main(String[] args) {
     *     static void exibirMenu() { ... }
     * }
     *
     * Funções são declaradas dentro da CLASSE, ao lado do main, e
     * nunca dentro dele.
     */


    /*
     * 6. DAR NOMES QUE NÃO DESCREVEM A TAREFA
     * -------------------------------------------------------------
     * Exemplo:
     *
     * static void funcao1() {
     *     System.out.println("Pedido confirmado!");
     * }
     *
     * Ao ler funcao1(); no main, ninguém sabe o que ela faz sem
     * abrir a função.
     *
     * O código compila, mas é difícil de entender e manter.
     *
     * Prefira:
     *
     * exibirConfirmacaoPedido();
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine uma receita de bolo em um livro de receitas.
     *
     * A receita é escrita UMA vez, com um nome: "Bolo de cenoura".
     *
     * Escrever a receita no livro não faz nenhum bolo aparecer. É
     * preciso decidir FAZER a receita.
     *
     * E sempre que alguém quiser um bolo de cenoura, basta dizer:
     *
     * "Faça o bolo de cenoura."
     *
     * Não é preciso reescrever todos os passos.
     *
     *
     * As funções funcionam da mesma forma:
     *
     * - escrever a receita no livro é a DECLARAÇÃO;
     *
     * - o nome da receita é o NOME da função;
     *
     * - os passos são o CORPO da função;
     *
     * - "faça o bolo de cenoura" é a CHAMADA;
     *
     * - fazer o bolo várias vezes é chamar a função várias vezes.
     *
     *
     * E se a receita for corrigida no livro?
     *
     * Todos os próximos bolos já sairão com a correção.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - CHAMANDO UMA FUNÇÃO
        // -------------------------------------------------

        exibirBoasVindas();

        /*
         * O Java salta para a função exibirBoasVindas, executa as
         * suas instruções e volta para a próxima linha do main.
         */


        // -------------------------------------------------
        // EXEMPLO 2 - A MESMA FUNÇÃO EM VÁRIOS PONTOS
        // -------------------------------------------------

        exibirSeparador();
        System.out.println("Pedido 1001 registrado");
        exibirSeparador();
        System.out.println("Pedido 1002 registrado");
        exibirSeparador();

        /*
         * exibirSeparador foi chamada três vezes.
         *
         * A linha de separação foi escrita uma única vez, dentro da
         * função.
         *
         * Para mudar o separador em todo o programa, basta alterar
         * a função.
         */


        // -------------------------------------------------
        // EXEMPLO 3 - O MAIN COMO UM ROTEIRO
        // -------------------------------------------------

        exibirCabecalhoLoja();
        exibirMenuPrincipal();
        exibirRodape();

        /*
         * Lendo apenas o main, entendemos as etapas:
         *
         * 1. exibir o cabeçalho;
         * 2. exibir o menu;
         * 3. exibir o rodapé.
         *
         * Os detalhes de cada etapa ficam dentro das funções.
         */


        // -------------------------------------------------
        // EXEMPLO 4 - CHAMANDO UMA FUNÇÃO DENTRO DE UM LAÇO
        // -------------------------------------------------

        for (int tentativa = 1; tentativa <= 3; tentativa++) {
            System.out.print("Tentativa " + tentativa + ": ");
            exibirMensagemCarregando();
        }

        /*
         * Uma função pode ser chamada de qualquer lugar do main,
         * inclusive dentro de laços e condicionais.
         */


        // -------------------------------------------------
        // EXEMPLO 5 - UMA FUNÇÃO CHAMANDO OUTRA
        // -------------------------------------------------

        exibirReciboCompleto();

        /*
         * exibirReciboCompleto chama, internamente, as funções
         * exibirCabecalhoLoja e exibirRodape.
         *
         * Funções podem ser montadas a partir de outras funções.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - CÓDIGO REPETIDO SEM FUNÇÃO
        // -------------------------------------------------

        System.out.println("Exemplo incorreto:");

        System.out.println("------------------------------");
        System.out.println("  Atendimento: seg a sex, 9h às 18h");
        System.out.println("  Contato: contato@lojaexemplo.com");
        System.out.println("------------------------------");

        System.out.println("Pedido 2001 confirmado");

        System.out.println("------------------------------");
        System.out.println("  Atendimento: seg a sex, 9h às 18h");
        System.out.println("  Contato: contato@lojaexemplo.com");
        System.out.println("------------------------------");

        System.out.println("Pedido 2002 confirmado");

        System.out.println("------------------------------");
        System.out.println("  Atendimento: seg a sex, 9h às 18h");
        System.out.println("  Contato: contato@lojaexemplo.com");
        System.out.println("------------------------------");

        /*
         * O mesmo bloco de 4 linhas foi copiado 3 vezes: 12 linhas.
         *
         * Problemas:
         *
         * - o código fica longo e repetitivo;
         *
         * - se o horário de atendimento mudar, é preciso alterar as
         *   3 cópias;
         *
         * - basta esquecer uma cópia para o programa exibir
         *   informações diferentes em cada lugar.
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador e funciona.
         *
         * O problema está na DUPLICAÇÃO: cada cópia é um ponto a
         * mais para manter e para errar.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - A MESMA SAÍDA COM UMA FUNÇÃO
        // -------------------------------------------------

        System.out.println("Exemplo correto:");

        exibirInformacoesAtendimento();
        System.out.println("Pedido 2001 confirmado");
        exibirInformacoesAtendimento();
        System.out.println("Pedido 2002 confirmado");
        exibirInformacoesAtendimento();

        /*
         * A saída é exatamente a mesma.
         *
         * Agora, o bloco de informações existe em um único lugar:
         * a função exibirInformacoesAtendimento.
         *
         * Para alterar o horário, basta mudar uma linha.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - FUNÇÃO DECLARADA E NUNCA CHAMADA
        // -------------------------------------------------

        System.out.println("Fim do expediente.");

        /*
         * Existe, mais abaixo nesta classe, a função
         * exibirAvisoManutencao.
         *
         * Ela foi declarada, mas nenhuma linha do main a chama.
         *
         * Por isso, a mensagem "Sistema em manutenção às 23h" NUNCA
         * aparece na execução.
         *
         * O compilador não aponta nenhum erro.
         *
         * Declarar uma função não a executa: é preciso chamá-la.
         */


        // -------------------------------------------------
        // ❌ EXEMPLOS QUE NÃO COMPILAM
        // -------------------------------------------------

        // exibirSeparador;
        // → faltam os parênteses da chamada (not a statement).

        // ExibirSeparador();
        // → cannot find symbol: o nome correto é exibirSeparador.

        // static void exibirTeste() { }
        // → não é possível declarar uma função dentro do main.

        /*
         * As linhas acima estão comentadas de propósito.
         *
         * Se forem descomentadas, o programa NÃO compila.
         */
    }


    // -----------------------------------------------------
    // FUNÇÕES AUXILIARES
    // -----------------------------------------------------

    // Exibe a mensagem inicial do sistema.
    static void exibirBoasVindas() {
        System.out.println("Bem-vindo ao sistema da loja!");
        System.out.println("Escolha uma opção no menu.");
    }

    // Exibe uma linha usada para separar blocos de informação.
    static void exibirSeparador() {
        System.out.println("------------------------------");
    }

    // Exibe o cabeçalho com o nome da loja.
    static void exibirCabecalhoLoja() {
        System.out.println("==============================");
        System.out.println("      LOJA CÓDIGO COMENTADO   ");
        System.out.println("==============================");
    }

    // Exibe as opções do menu principal.
    static void exibirMenuPrincipal() {
        System.out.println("1 - Consultar pedidos");
        System.out.println("2 - Novo pedido");
        System.out.println("3 - Sair");
    }

    // Exibe o rodapé padrão das telas.
    static void exibirRodape() {
        System.out.println("Obrigado pela preferência!");
    }

    // Exibe uma mensagem de carregamento.
    static void exibirMensagemCarregando() {
        System.out.println("carregando...");
    }

    // Monta um recibo reutilizando outras funções.
    static void exibirReciboCompleto() {
        exibirCabecalhoLoja();
        System.out.println("Recibo de compra");
        System.out.println("Pagamento aprovado");
        exibirRodape();
    }

    // Exibe o horário e o contato do atendimento.
    static void exibirInformacoesAtendimento() {
        System.out.println("------------------------------");
        System.out.println("  Atendimento: seg a sex, 9h às 18h");
        System.out.println("  Contato: contato@lojaexemplo.com");
        System.out.println("------------------------------");
    }

    // ❌ Declarada, mas nunca chamada pelo main.
    static void exibirAvisoManutencao() {
        System.out.println("Sistema em manutenção às 23h");
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Crie um programa para um cinema com as funções:
     *
     * exibirCabecalhoCinema()
     *
     * → exibe o nome do cinema entre linhas de "=".
     *
     * exibirProgramacao()
     *
     * → exibe três filmes e seus horários.
     *
     * exibirAvisoSala()
     *
     * → exibe "Desligue o celular e aproveite a sessão!".
     *
     *
     * No main:
     *
     * 1. chame exibirCabecalhoCinema;
     *
     * 2. chame exibirProgramacao;
     *
     * 3. utilize um for para simular 3 sessões, chamando
     *    exibirAvisoSala no início de cada uma.
     *
     *
     * Antes de escrever o código, responda:
     *
     * 1 → Onde as funções devem ser declaradas?
     *
     * 2 → Quantas vezes a mensagem do aviso será exibida?
     *
     * 3 → O que acontece se você declarar exibirAvisoSala, mas
     *     esquecer de chamá-la no for?
     *
     *
     * DESAFIO:
     *
     * Crie a função exibirTelaInicial, que chama
     * exibirCabecalhoCinema e exibirProgramacao.
     *
     * Depois, chame exibirTelaInicial duas vezes no main.
     *
     * Responda: se o nome do cinema mudar, quantas linhas você
     * precisará alterar?
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * Em muitas linguagens, como Python e JavaScript, existem
     * funções "soltas", fora de qualquer classe.
     *
     * Em Java, todo método pertence a uma classe. Por isso, em Java
     * o termo mais usado é MÉTODO, e não função.
     *
     * Neste módulo de Lógica de Programação, usamos os dois termos
     * como sinônimos.
     *
     *
     * Outra curiosidade: o próprio System.out.println é uma chamada
     * de método.
     *
     * println é um método que alguém escreveu uma vez, e que nós
     * chamamos milhares de vezes sem precisar saber como ele
     * funciona por dentro.
     *
     * Esse é exatamente o poder das funções.
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * Uma função (método) é um bloco de instruções com um nome, que
     * pode ser executado sempre que necessário.
     *
     * Declaração:
     *
     * static void nomeDaFuncao() {
     *     ...
     * }
     *
     * Chamada:
     *
     * nomeDaFuncao();
     *
     *
     * - declarar NÃO executa a função;
     *
     * - a chamada executa a função e depois volta para a linha
     *   seguinte;
     *
     * - a mesma função pode ser chamada várias vezes, de vários
     *   lugares;
     *
     * - funções são declaradas dentro da classe, fora do main;
     *
     * - void indica que a função não devolve valor;
     *
     * - cada função possui o seu próprio escopo.
     *
     *
     * Boas práticas:
     *
     * - nomes com verbos, em camelCase;
     *
     * - uma tarefa por função;
     *
     * - funções curtas.
     *
     *
     * Portanto:
     *
     * ESCREVA UMA VEZ, CHAME QUANTAS VEZES PRECISAR.
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - Defining Methods:
     *   https://docs.oracle.com/javase/tutorial/java/javaOO/methods.html
     *
     * - Java Language Specification - Method Declarations:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.4
     */
}
