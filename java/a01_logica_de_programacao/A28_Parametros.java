package a01_logica_de_programacao;
/**
 * A28 - Parâmetros
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A28
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Tipos de Dados, Escopo de Variáveis, Funções
 * @proximos       Retorno de Funções
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A28_Parametros {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * Parâmetros são variáveis declaradas entre os parênteses de
     * uma função, que permitem que ela RECEBA valores de quem a
     * chama.
     *
     * Na aula anterior, nossas funções sempre faziam exatamente a
     * mesma coisa:
     *
     * static void exibirBoasVindas() {
     *     System.out.println("Bem-vindo, Ana!");
     * }
     *
     * Essa função só sabe dar boas-vindas para a Ana.
     *
     *
     * Com um parâmetro, a função passa a trabalhar com valores
     * diferentes a cada chamada:
     *
     * static void exibirBoasVindas(String nome) {
     *     System.out.println("Bem-vindo, " + nome + "!");
     * }
     *
     * Chamadas:
     *
     * exibirBoasVindas("Ana");    → Bem-vindo, Ana!
     * exibirBoasVindas("Bruno");  → Bem-vindo, Bruno!
     *
     * O mesmo código, com resultados diferentes.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * Na DECLARAÇÃO, indicamos o tipo e o nome de cada parâmetro:
     *
     * static void exibirBoasVindas(String nome) {
     *     ...
     * }
     *
     * Na CHAMADA, informamos o valor que será usado:
     *
     * exibirBoasVindas("Ana");
     *
     *
     * Quando a chamada acontece, o Java:
     *
     * 1. avalia o valor informado na chamada ("Ana");
     *
     * 2. cria a variável nome dentro da função;
     *
     * 3. COPIA o valor "Ana" para essa variável;
     *
     * 4. executa a função;
     *
     * 5. ao terminar, a variável nome deixa de existir.
     *
     *
     * Dentro da função, o parâmetro é usado como qualquer outra
     * variável local.
     */


    /*
     * PARÂMETRO E ARGUMENTO
     * -------------------------------------------------------------
     * Esses dois termos aparecem juntos e são muito confundidos.
     *
     *
     * PARÂMETRO
     *
     * → a variável declarada na DEFINIÇÃO da função.
     *
     * static void exibirBoasVindas(String nome)
     *                              ^^^^^^^^^^^
     *                              parâmetro
     *
     *
     * ARGUMENTO
     *
     * → o valor enviado na CHAMADA da função.
     *
     * exibirBoasVindas("Ana");
     *                  ^^^^^
     *                  argumento
     *
     *
     * Uma forma de lembrar:
     *
     * PARÂMETRO é o "espaço reservado" que a função oferece.
     *
     * ARGUMENTO é o "valor real" que preenche esse espaço.
     *
     *
     * O argumento pode ser:
     *
     * - um valor escrito diretamente: exibirBoasVindas("Ana");
     *
     * - uma variável: exibirBoasVindas(nomeCliente);
     *
     * - uma expressão: exibirTotal(preco * quantidade);
     */


    /*
     * VÁRIOS PARÂMETROS
     * -------------------------------------------------------------
     * Uma função pode receber vários parâmetros, separados por
     * vírgula, e cada um com o seu próprio tipo:
     *
     * static void exibirProduto(String nome, double preco, int estoque) {
     *     System.out.println(
     *             nome + " | R$ " + preco + " | " + estoque + " un."
     *     );
     * }
     *
     * Chamada:
     *
     * exibirProduto("Mouse", 89.90, 15);
     *
     *
     * Os argumentos são associados aos parâmetros pela POSIÇÃO:
     *
     *   exibirProduto("Mouse", 89.90, 15);
     *                    |       |     |
     *                    v       v     v
     *   (String nome, double preco, int estoque)
     *
     * 1º argumento → 1º parâmetro
     * 2º argumento → 2º parâmetro
     * 3º argumento → 3º parâmetro
     *
     *
     * O Java NÃO associa pelos nomes.
     *
     * Por isso, a ORDEM dos argumentos importa.
     */


    /*
     * AS REGRAS DA CHAMADA
     * -------------------------------------------------------------
     * Para que a chamada compile, os argumentos precisam respeitar
     * três regras:
     *
     * 1. QUANTIDADE
     *
     * A mesma quantidade de argumentos e parâmetros.
     *
     *
     * 2. ORDEM
     *
     * Na mesma ordem em que os parâmetros foram declarados.
     *
     *
     * 3. TIPO
     *
     * Cada argumento deve ser compatível com o tipo do parâmetro
     * correspondente.
     *
     * As regras de conversão são as mesmas vistas em Tipos de
     * Dados:
     *
     * - um int pode ser enviado para um parâmetro double
     *   (conversão automática do menor para o maior);
     *
     * - um double NÃO pode ser enviado para um parâmetro int sem
     *   casting.
     */


    /*
     * O PARÂMETRO RECEBE UMA CÓPIA
     * -------------------------------------------------------------
     * Quando enviamos uma variável de tipo primitivo como argumento,
     * o parâmetro recebe uma CÓPIA do valor.
     *
     * Exemplo:
     *
     * static void aplicarBonus(int pontos) {
     *     pontos = pontos + 100;
     * }
     *
     * int pontosCliente = 50;
     *
     * aplicarBonus(pontosCliente);
     *
     * System.out.println(pontosCliente);
     *
     * Resultado:
     *
     * 50
     *
     * A função alterou a CÓPIA (pontos), e não a variável original
     * (pontosCliente).
     *
     * Esse comportamento é chamado de PASSAGEM POR VALOR.
     *
     *
     * Então, como uma função pode devolver um resultado para quem a
     * chamou?
     *
     * Usando RETORNO, o tema da próxima aula.
     */


    /*
     * ESCOPO DOS PARÂMETROS
     * -------------------------------------------------------------
     * O parâmetro é uma variável LOCAL da função.
     *
     * - ele existe apenas dentro da função;
     *
     * - ele é criado a cada chamada;
     *
     * - ele deixa de existir quando a função termina.
     *
     *
     * Por isso, o nome do parâmetro e o nome da variável usada como
     * argumento podem ser iguais ou diferentes:
     *
     * static void exibirBoasVindas(String nome) { ... }
     *
     * String nomeCliente = "Ana";
     * exibirBoasVindas(nomeCliente);
     *
     * nomeCliente pertence ao main.
     *
     * nome pertence à função.
     *
     * São duas variáveis diferentes, cada uma no seu escopo.
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Sem parâmetros, teríamos que criar uma função para cada
     * situação:
     *
     * static void exibirBoasVindasAna() { ... }
     * static void exibirBoasVindasBruno() { ... }
     * static void exibirBoasVindasCarla() { ... }
     *
     * Isso traria de volta o problema da repetição que as funções
     * resolveram.
     *
     *
     * Além disso, as funções não conseguem acessar as variáveis do
     * main, por causa do escopo.
     *
     *
     * Os parâmetros existem para:
     *
     * - tornar as funções GENÉRICAS, capazes de trabalhar com
     *   valores diferentes;
     *
     * - ENVIAR informações de quem chama para dentro da função;
     *
     * - REUTILIZAR o mesmo código em situações diferentes.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Use parâmetros quando:
     *
     * - a função precisa de uma informação que vem de fora;
     *
     * - a mesma tarefa deve ser feita com valores diferentes;
     *
     * - existem várias funções quase iguais, mudando apenas um
     *   valor.
     *
     *
     * É muito comum usar parâmetros para:
     *
     * - exibir dados de um cliente ou produto;
     * - formatar mensagens;
     * - imprimir tabuadas, recibos e relatórios;
     * - repetir uma ação uma quantidade definida de vezes.
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     *
     * 1. PARÂMETROS QUE NUNCA MUDAM
     *
     * Se todas as chamadas enviam sempre o mesmo valor, o parâmetro
     * talvez não seja necessário.
     *
     *
     * 2. PARÂMETROS DEMAIS
     *
     * Uma função com 6, 7 ou 8 parâmetros é difícil de chamar e
     * fácil de errar a ordem.
     *
     * Muitas vezes, isso indica que a função está fazendo coisas
     * demais, ou que os dados poderiam ser agrupados (assunto do
     * módulo de Programação Orientada a Objetos).
     *
     *
     * 3. PARÂMETROS QUE NÃO SÃO USADOS
     *
     * Um parâmetro que a função ignora confunde quem chama a
     * função.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Tornam as funções reutilizáveis com valores diferentes.
     * - Permitem enviar dados do main para as funções.
     * - Evitam criar várias funções quase iguais.
     * - O compilador confere a quantidade e os tipos dos
     *   argumentos.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - A ordem dos argumentos precisa ser respeitada.
     * - Argumentos do mesmo tipo trocados de lugar não geram erro
     *   de compilação.
     * - Muitos parâmetros tornam a chamada difícil de ler.
     * - Alterar o parâmetro dentro da função não altera a variável
     *   original.
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. DÊ NOMES CLAROS AOS PARÂMETROS
     *
     * Prefira:
     *
     * static void exibirProduto(String nomeProduto, double preco)
     *
     * em vez de:
     *
     * static void exibirProduto(String a, double b)
     *
     *
     * 2. USE POUCOS PARÂMETROS
     *
     * Até três ou quatro parâmetros costumam ser fáceis de
     * acompanhar.
     *
     *
     * 3. ORDENE OS PARÂMETROS DE FORMA NATURAL
     *
     * Siga a ordem em que a informação costuma ser pensada:
     *
     * nome, idade, cidade
     *
     * produto, preço, quantidade
     *
     *
     * 4. CONFIRA A ORDEM AO CHAMAR
     *
     * Principalmente quando existem parâmetros do mesmo tipo.
     *
     *
     * 5. USE VARIÁVEIS COM NOMES CLAROS COMO ARGUMENTOS
     *
     * exibirProduto(nomeProduto, precoProduto);
     *
     * é mais fácil de conferir do que:
     *
     * exibirProduto("Teclado", 149.9);
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. PASSAR ARGUMENTOS DO MESMO TIPO NA ORDEM ERRADA
     *
     * Declaração:
     *
     * static void exibirCadastro(String nome, String cidade)
     *
     * Chamada:
     *
     * exibirCadastro("Brasília", "Ana");
     *
     * Resultado:
     *
     * "Cliente: Brasília | Cidade: Ana"
     *
     * Os dois parâmetros são String, então o compilador aceita.
     *
     * O código compila e executa.
     *
     * O problema é de LÓGICA: os valores foram para os parâmetros
     * errados.
     */


    /*
     * 2. PASSAR ARGUMENTOS DE TIPOS DIFERENTES NA ORDEM ERRADA
     * -------------------------------------------------------------
     * Declaração:
     *
     * static void exibirCliente(String nome, int idade)
     *
     * Chamada que não compila:
     *
     * exibirCliente(28, "Ana");
     *
     * O compilador apresenta um erro semelhante a:
     *
     * incompatible types: int cannot be converted to String
     *
     * Aqui, pelo menos, o compilador avisa.
     */


    /*
     * 3. QUANTIDADE ERRADA DE ARGUMENTOS
     * -------------------------------------------------------------
     * Chamada que não compila:
     *
     * exibirCliente("Ana");
     *
     * O compilador apresenta um erro semelhante a:
     *
     * method exibirCliente in class ... cannot be applied to given
     * types
     *
     * A função espera dois argumentos e recebeu apenas um.
     */


    /*
     * 4. TIPO INCOMPATÍVEL
     * -------------------------------------------------------------
     * Chamada que não compila:
     *
     * exibirCliente("Ana", 28.5);
     *
     * O compilador apresenta um erro semelhante a:
     *
     * incompatible types: possible lossy conversion from double to
     * int
     *
     * O parâmetro idade é int, e 28.5 é double.
     */


    /*
     * 5. ESPERAR QUE A FUNÇÃO ALTERE A VARIÁVEL ORIGINAL
     * -------------------------------------------------------------
     * Como vimos, o parâmetro recebe uma CÓPIA do valor.
     *
     * Alterar o parâmetro dentro da função não muda a variável
     * usada como argumento no main.
     *
     * O código compila, mas o resultado não é o esperado.
     */


    /*
     * 6. REPETIR O TIPO NA CHAMADA
     * -------------------------------------------------------------
     * Chamada que não compila:
     *
     * exibirCliente(String "Ana", int 28);
     *
     * O tipo é escrito apenas na DECLARAÇÃO dos parâmetros.
     *
     * Na chamada, informamos somente os valores:
     *
     * exibirCliente("Ana", 28);
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine um formulário de inscrição em papel.
     *
     * O formulário tem campos fixos:
     *
     * Nome: ________
     * Idade: ________
     * Cidade: ________
     *
     * Cada pessoa preenche os MESMOS campos com dados DIFERENTES.
     *
     *
     * Os parâmetros funcionam da mesma forma:
     *
     * - o formulário é a FUNÇÃO;
     *
     * - os campos em branco são os PARÂMETROS;
     *
     * - o que cada pessoa escreve nos campos são os ARGUMENTOS.
     *
     *
     * E se alguém escrever a cidade no campo do nome?
     *
     * O formulário aceita: os dois campos são texto.
     *
     * Mas a inscrição fica sem sentido.
     *
     * Esse é o erro de passar argumentos na ordem errada.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - UM PARÂMETRO
        // -------------------------------------------------

        exibirBoasVindas("Ana");
        exibirBoasVindas("Bruno");
        exibirBoasVindas("Carla");

        /*
         * A mesma função foi chamada três vezes, com argumentos
         * diferentes.
         *
         * Em cada chamada, o parâmetro nome recebe um valor novo.
         */


        // -------------------------------------------------
        // EXEMPLO 2 - VARIÁVEL COMO ARGUMENTO
        // -------------------------------------------------

        String nomeCliente = "Diego";

        exibirBoasVindas(nomeCliente);

        /*
         * O valor de nomeCliente ("Diego") foi copiado para o
         * parâmetro nome.
         *
         * nomeCliente pertence ao main; nome pertence à função.
         */


        // -------------------------------------------------
        // EXEMPLO 3 - VÁRIOS PARÂMETROS DE TIPOS DIFERENTES
        // -------------------------------------------------

        exibirProduto("Mouse sem fio", 89.90, 15);
        exibirProduto("Teclado mecânico", 249.90, 4);
        exibirProduto("Monitor 24 polegadas", 899.00, 0);

        /*
         * Cada chamada envia três argumentos, na ordem:
         *
         * String → nome do produto
         * double → preço
         * int    → quantidade em estoque
         *
         * A função usa o parâmetro estoque em um operador ternário
         * para exibir a situação do produto.
         */


        // -------------------------------------------------
        // EXEMPLO 4 - EXPRESSÃO COMO ARGUMENTO
        // -------------------------------------------------

        double precoUnitario = 35.0;
        int quantidadeComprada = 4;

        exibirValorTotal(precoUnitario * quantidadeComprada);

        /*
         * A expressão precoUnitario * quantidadeComprada é calculada
         * ANTES da chamada.
         *
         * O resultado (140.0) é enviado como argumento.
         */


        // -------------------------------------------------
        // EXEMPLO 5 - PARÂMETRO CONTROLANDO UM LAÇO
        // -------------------------------------------------

        exibirTabuada(3);
        exibirTabuada(7);

        /*
         * O parâmetro numero define qual tabuada será exibida.
         *
         * Sem parâmetro, seria preciso uma função para cada tabuada.
         */


        // -------------------------------------------------
        // EXEMPLO 6 - CONVERSÃO AUTOMÁTICA DE TIPO
        // -------------------------------------------------

        exibirValorTotal(100);

        /*
         * O parâmetro de exibirValorTotal é double, e 100 é int.
         *
         * O int é convertido automaticamente para double (100.0),
         * como vimos em Tipos de Dados.
         */


        // -------------------------------------------------
        // EXEMPLO 7 - O PARÂMETRO RECEBE UMA CÓPIA
        // -------------------------------------------------

        int pontosCliente = 50;

        aplicarBonus(pontosCliente);

        System.out.println("Pontos no main após a função: " + pontosCliente);

        /*
         * Dentro da função, o parâmetro passou para 150.
         *
         * No main, pontosCliente continua 50.
         *
         * A função alterou apenas a CÓPIA do valor.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - ARGUMENTOS NA ORDEM CERTA
        // -------------------------------------------------

        String nomeCadastro = "Ana";
        String cidadeCadastro = "Brasília";

        System.out.print("Exemplo correto: ");
        exibirCadastro(nomeCadastro, cidadeCadastro);

        /*
         * A ordem dos argumentos segue a ordem dos parâmetros:
         *
         * (String nome, String cidade)
         *
         * nomeCadastro   → nome
         * cidadeCadastro → cidade
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - ARGUMENTOS FORA DE ORDEM
        // -------------------------------------------------

        System.out.print("Exemplo incorreto: ");
        exibirCadastro(cidadeCadastro, nomeCadastro);

        /*
         * O resultado será:
         *
         * Cliente: Brasília | Cidade: Ana
         *
         * Por quê?
         *
         * Os argumentos são associados aos parâmetros pela POSIÇÃO,
         * e não pelo nome das variáveis:
         *
         * cidadeCadastro → 1º parâmetro (nome)
         * nomeCadastro   → 2º parâmetro (cidade)
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador, porque os dois
         * parâmetros são String.
         *
         * O erro está na ORDEM dos argumentos, e o resultado não faz
         * sentido.
         */


        // -------------------------------------------------
        // ❌ EXEMPLOS QUE NÃO COMPILAM
        // -------------------------------------------------

        // exibirCliente(28, "Ana");
        // → incompatible types: int cannot be converted to String.

        // exibirCliente("Ana");
        // → cannot be applied to given types: falta um argumento.

        // exibirCliente("Ana", 28.5);
        // → possible lossy conversion from double to int.

        // exibirCliente(String "Ana", int 28);
        // → o tipo não é escrito na chamada.

        /*
         * As linhas acima estão comentadas de propósito.
         *
         * Se forem descomentadas, o programa NÃO compila.
         */


        // -------------------------------------------------
        // ✔ FORMA CORRETA DA CHAMADA ANTERIOR
        // -------------------------------------------------

        exibirCliente("Ana", 28);
    }


    // -----------------------------------------------------
    // FUNÇÕES AUXILIARES
    // -----------------------------------------------------

    // Recebe um nome e exibe uma mensagem de boas-vindas personalizada.
    static void exibirBoasVindas(String nome) {
        System.out.println("Bem-vindo, " + nome + "!");
    }

    // Recebe os dados de um produto e exibe a sua situação no estoque.
    static void exibirProduto(String nomeProduto, double preco, int estoque) {
        String situacao = estoque > 0 ? "disponível" : "esgotado";

        System.out.println(
                nomeProduto + " | R$ " + preco + " | " + estoque + " un. | "
                        + situacao
        );
    }

    // Recebe um valor já calculado e exibe como total da compra.
    static void exibirValorTotal(double valorTotal) {
        System.out.println("Valor total: R$ " + valorTotal);
    }

    // Recebe um número e exibe a sua tabuada de 1 a 5.
    static void exibirTabuada(int numero) {
        System.out.println("Tabuada do " + numero + ":");

        for (int multiplicador = 1; multiplicador <= 5; multiplicador++) {
            System.out.println(
                    "  " + numero + " x " + multiplicador + " = "
                            + (numero * multiplicador)
            );
        }
    }

    // Altera apenas a cópia recebida no parâmetro.
    static void aplicarBonus(int pontos) {
        pontos = pontos + 100;

        System.out.println("Pontos dentro da função: " + pontos);
    }

    // Recebe nome e cidade, nessa ordem.
    static void exibirCadastro(String nome, String cidade) {
        System.out.println("Cliente: " + nome + " | Cidade: " + cidade);
    }

    // Recebe nome e idade, nessa ordem e com tipos diferentes.
    static void exibirCliente(String nome, int idade) {
        System.out.println("Cliente " + nome + ", " + idade + " anos");
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Crie a função:
     *
     * static void exibirParcelamento(double valorCompra, int parcelas)
     *
     * Ela deve exibir:
     *
     * "Compra de R$ X em Y parcelas de R$ Z"
     *
     * onde Z é o valor da compra dividido pela quantidade de
     * parcelas.
     *
     * No main, chame a função três vezes:
     *
     * exibirParcelamento(1200.0, 12);
     * exibirParcelamento(1200.0, 6);
     * exibirParcelamento(450.0, 3);
     *
     *
     * Antes de executar, responda:
     *
     * 1 → Quais são os parâmetros da função?
     *
     * 2 → Quais são os argumentos da primeira chamada?
     *
     * 3 → O que aconteceria com a chamada exibirParcelamento(12, 1200.0)?
     *     Ela compila? Por quê?
     *
     *
     * DESAFIO:
     *
     * Crie a função:
     *
     * static void exibirLinha(char simbolo, int tamanho)
     *
     * Ela deve exibir o símbolo repetido "tamanho" vezes, na mesma
     * linha, usando um for.
     *
     * Exemplos:
     *
     * exibirLinha('=', 10); → ==========
     *
     * exibirLinha('*', 5);  → *****
     *
     * Depois, use a função para montar um cabeçalho com uma linha
     * acima e outra abaixo do nome de uma loja.
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * O main também possui um parâmetro:
     *
     * public static void main(String[] args)
     *
     * args recebe informações enviadas ao programa quando ele é
     * executado pelo terminal.
     *
     * String[] indica um VETOR de Strings, estrutura que será
     * estudada mais adiante no roadmap.
     *
     *
     * Outra curiosidade: em Java, duas funções podem ter o MESMO
     * nome, desde que tenham parâmetros diferentes:
     *
     * static void exibir(String texto) { ... }
     *
     * static void exibir(int numero) { ... }
     *
     * O Java escolhe qual executar de acordo com os argumentos da
     * chamada.
     *
     * Esse recurso é chamado de SOBRECARGA (overloading).
     *
     * No roadmap, ele aparece no módulo de Programação Orientada a
     * Objetos, junto com a Sobrecarga de Construtores.
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * Parâmetros permitem que uma função receba valores de quem a
     * chama.
     *
     * Declaração:
     *
     * static void nomeDaFuncao(tipo parametro1, tipo parametro2) {
     *     ...
     * }
     *
     * Chamada:
     *
     * nomeDaFuncao(argumento1, argumento2);
     *
     *
     * PARÂMETRO → variável na declaração da função
     *
     * ARGUMENTO → valor enviado na chamada
     *
     *
     * Os argumentos devem respeitar:
     *
     * - a QUANTIDADE de parâmetros;
     *
     * - a ORDEM dos parâmetros;
     *
     * - os TIPOS dos parâmetros.
     *
     *
     * A associação é feita pela POSIÇÃO.
     *
     * Argumentos do mesmo tipo trocados de lugar compilam, mas
     * produzem resultados sem sentido.
     *
     *
     * O parâmetro recebe uma CÓPIA do valor: alterar o parâmetro não
     * altera a variável original.
     *
     *
     * Portanto:
     *
     * O MESMO CÓDIGO, COM VALORES DIFERENTES A CADA CHAMADA.
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - Passing Information to a Method or a
     *   Constructor:
     *   https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html
     *
     * - Java Language Specification - Formal Parameters:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.4.1
     */
}
