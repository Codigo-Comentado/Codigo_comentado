package a01_logica_de_programacao;
/**
 * A18 - switch
 *
 * @modulo         Lógica de Programação
 * @roadmap        Módulo 1 → A18
 * @trilha         Java → Lógica de Programação → Básico
 * @nivel          🟢 Básico
 * @prerequisitos  Operadores Relacionais, Estruturas Condicionais,
 *                 if, if / else, else if
 * @proximos       Operador Ternário
 *
 * @autor          Morcineck
 * @atualizado     30/11/2026
 * @tempoLeitura   20 min
 */
public class A18_Switch {

    /*
     * O QUE É?
     * -------------------------------------------------------------
     * O switch é uma estrutura condicional que escolhe um caminho
     * a partir do VALOR de uma única variável ou expressão.
     *
     * Na aula anterior, vimos que o else if permite trabalhar com
     * vários caminhos possíveis.
     *
     * Porém, existem situações em que comparamos a MESMA variável
     * com vários valores exatos:
     *
     * if (dia == 1) {
     *     System.out.println("Domingo");
     * } else if (dia == 2) {
     *     System.out.println("Segunda-feira");
     * } else if (dia == 3) {
     *     System.out.println("Terça-feira");
     * } else {
     *     System.out.println("Dia inválido");
     * }
     *
     * O switch permite escrever essa mesma decisão de forma mais
     * organizada:
     *
     * switch (dia) {
     *     case 1:
     *         System.out.println("Domingo");
     *         break;
     *     case 2:
     *         System.out.println("Segunda-feira");
     *         break;
     *     case 3:
     *         System.out.println("Terça-feira");
     *         break;
     *     default:
     *         System.out.println("Dia inválido");
     * }
     *
     * Em vez de repetir:
     *
     * dia == ...
     *
     * em cada condição, informamos a variável uma única vez e
     * listamos os valores possíveis.
     */


    /*
     * COMO FUNCIONA?
     * -------------------------------------------------------------
     * A estrutura básica é:
     *
     * switch (expressao) {
     *
     *     case valor1:
     *         // Executado se expressao for igual a valor1.
     *         break;
     *
     *     case valor2:
     *         // Executado se expressao for igual a valor2.
     *         break;
     *
     *     default:
     *         // Executado se nenhum case corresponder.
     * }
     *
     *
     * O Java executa o switch em etapas:
     *
     * 1. avalia a expressão entre parênteses;
     *
     * 2. procura o case com o valor IGUAL ao resultado;
     *
     * 3. começa a executar as instruções a partir desse case;
     *
     * 4. ao encontrar um break, sai do switch;
     *
     * 5. continua a execução após a estrutura.
     *
     *
     * Se nenhum case corresponder, o Java executa o default, quando
     * ele existir.
     */


    /*
     * AS PARTES DO SWITCH
     * -------------------------------------------------------------
     *
     * switch (expressao)
     *
     * → a variável ou expressão cujo valor será analisado.
     *
     *
     * case valor:
     *
     * → um valor possível para a expressão.
     *
     * Observe os dois-pontos (:) depois do valor.
     *
     *
     * break;
     *
     * → encerra o switch.
     *
     * Sem ele, o Java continua executando os próximos cases.
     *
     *
     * default:
     *
     * → o caminho utilizado quando nenhum case corresponde ao valor.
     *
     * Ele funciona de forma parecida com o else final de uma cadeia
     * de else if.
     */


    /*
     * O SWITCH COMPARA IGUALDADE
     * -------------------------------------------------------------
     * Esta é uma das regras mais importantes do switch:
     *
     * Cada case verifica se a expressão é IGUAL a um valor.
     *
     * Exemplo:
     *
     * int opcao = 2;
     *
     * switch (opcao) {
     *     case 1:
     *         System.out.println("Consultar saldo");
     *         break;
     *     case 2:
     *         System.out.println("Realizar saque");
     *         break;
     *     case 3:
     *         System.out.println("Realizar depósito");
     *         break;
     * }
     *
     * Avaliação:
     *
     * opcao vale 2
     *
     * case 1 → 2 é igual a 1? Não.
     *
     * case 2 → 2 é igual a 2? Sim.
     *
     * Resultado:
     *
     * "Realizar saque"
     *
     * Depois disso, o break encerra o switch.
     *
     *
     * Por isso, o switch NÃO aceita condições como:
     *
     * case opcao > 2:
     *
     * ou:
     *
     * case nota >= 7:
     *
     * Cada case deve ser um valor fixo.
     */


    /*
     * FLUXO DE EXECUÇÃO
     * -------------------------------------------------------------
     *
     * Imagine:
     *
     *                       switch (dia)
     *                            |
     *         +---------+--------+--------+---------+
     *         |         |                 |         |
     *       case 1    case 2     ...    case 7    default
     *         |         |                 |         |
     *         v         v                 v         v
     *     "Domingo" "Segunda"         "Sábado"  "Inválido"
     *         |         |                 |         |
     *       break     break             break       |
     *         |         |                 |         |
     *         +---------+--------+--------+---------+
     *                            |
     *                            v
     *               continua após o switch
     *
     * O Java "salta" diretamente para o case correspondente.
     *
     * Com o break em cada case, apenas um caminho é executado.
     */


    /*
     * O PAPEL DO BREAK
     * -------------------------------------------------------------
     * O break é o que impede o Java de continuar para os próximos
     * cases.
     *
     * Quando o Java encontra o case correspondente, ele começa a
     * executar a partir dali e SEGUE PARA BAIXO, até encontrar:
     *
     * - um break;
     *
     * ou:
     *
     * - o fim do switch.
     *
     *
     * Esse comportamento de "cair" para o próximo case é chamado
     * de FALL-THROUGH.
     *
     * Exemplo sem break:
     *
     * int nivel = 1;
     *
     * switch (nivel) {
     *     case 1:
     *         System.out.println("Nível 1");
     *     case 2:
     *         System.out.println("Nível 2");
     *     case 3:
     *         System.out.println("Nível 3");
     * }
     *
     * Resultado:
     *
     * Nível 1
     * Nível 2
     * Nível 3
     *
     * O Java encontrou o case 1, executou o seu bloco e, como não
     * existia break, continuou executando os cases seguintes.
     *
     * Na maioria das vezes, isso é um ERRO.
     */


    /*
     * CASES AGRUPADOS
     * -------------------------------------------------------------
     * Existe uma situação em que o fall-through é útil: quando
     * vários valores devem executar o MESMO bloco.
     *
     * Exemplo:
     *
     * switch (dia) {
     *     case 1:
     *     case 7:
     *         System.out.println("Fim de semana");
     *         break;
     *     case 2:
     *     case 3:
     *     case 4:
     *     case 5:
     *     case 6:
     *         System.out.println("Dia útil");
     *         break;
     *     default:
     *         System.out.println("Dia inválido");
     * }
     *
     * Se dia for 7:
     *
     * case 7 → corresponde.
     *
     * O Java executa:
     *
     * "Fim de semana"
     *
     * e encontra o break.
     *
     *
     * Se dia for 1:
     *
     * case 1 → corresponde.
     *
     * O case 1 não possui instruções, então o Java "cai" para o
     * case 7, executa:
     *
     * "Fim de semana"
     *
     * e encontra o break.
     *
     *
     * Aqui, a ausência do break é PROPOSITAL.
     *
     * Os cases vazios funcionam como:
     *
     * dia == 1 || dia == 7
     */


    /*
     * O DEFAULT
     * -------------------------------------------------------------
     * O default é executado quando nenhum case corresponde ao valor
     * da expressão.
     *
     * Exemplo:
     *
     * int dia = 9;
     *
     * switch (dia) {
     *     case 1:
     *         System.out.println("Domingo");
     *         break;
     *     ...
     *     case 7:
     *         System.out.println("Sábado");
     *         break;
     *     default:
     *         System.out.println("Dia inválido");
     * }
     *
     * Não existe case 9.
     *
     * Portanto:
     *
     * default → "Dia inválido"
     *
     *
     * O default não é obrigatório.
     *
     * Sem ele, se nenhum case corresponder, nenhum bloco é executado
     * e o programa continua normalmente.
     *
     * Por convenção, o default é escrito por ÚLTIMO.
     */


    /*
     * QUAIS TIPOS PODEM SER USADOS?
     * -------------------------------------------------------------
     * No switch tradicional, a expressão pode ser dos tipos:
     *
     * - int, short, byte e char;
     *
     * - String;
     *
     * - enum (estudado no módulo de Programação Orientada a
     *   Objetos).
     *
     *
     * O switch tradicional NÃO aceita:
     *
     * - long;
     * - float;
     * - double;
     * - boolean.
     *
     * Exemplo que não compila:
     *
     * double nota = 7.5;
     *
     * switch (nota) {
     *     ...
     * }
     *
     * Para trabalhar com decimais, faixas de valores e condições
     * verdadeiro/falso, utilizamos if, if / else e else if.
     */


    /*
     * POR QUE EXISTE?
     * -------------------------------------------------------------
     * Existem decisões em que uma única informação pode assumir
     * vários valores conhecidos.
     *
     * Por exemplo:
     *
     * - opção escolhida em um menu: 1, 2, 3, 4;
     *
     * - dia da semana: 1 a 7;
     *
     * - mês do ano: 1 a 12;
     *
     * - status de um pedido: "PAGO", "ENVIADO", "ENTREGUE";
     *
     * - categoria de um cliente: 'A', 'B', 'C'.
     *
     *
     * Representar essas decisões com uma longa cadeia de else if
     * funciona, mas obriga a repetir a mesma comparação várias
     * vezes.
     *
     * O switch existe para deixar esse tipo de decisão mais
     * organizado e mais fácil de ler.
     */


    /*
     * QUANDO USAR?
     * -------------------------------------------------------------
     * Utilize switch quando:
     *
     * - a decisão depende de UMA única variável ou expressão;
     *
     * - essa variável é comparada com VALORES EXATOS;
     *
     * - existem vários valores possíveis;
     *
     * - apenas um caminho deve ser executado para cada valor.
     *
     *
     * É muito comum utilizar switch para:
     *
     * - menus de opções;
     * - dias da semana;
     * - meses;
     * - códigos;
     * - status;
     * - categorias.
     */


    /*
     * QUANDO EVITAR?
     * -------------------------------------------------------------
     * Evite o switch quando a decisão depender de:
     *
     *
     * 1. FAIXAS DE VALORES
     *
     * nota >= 9
     * nota >= 7
     * nota >= 5
     *
     * O switch compara igualdade, então não representa faixas.
     *
     * Nesse caso, else if é a estrutura adequada.
     *
     *
     * 2. CONDIÇÕES COMPOSTAS
     *
     * idade >= 18 && possuiCnh
     *
     * Condições com &&, || e ! devem ser escritas com if.
     *
     *
     * 3. VARIÁVEIS DIFERENTES
     *
     * if (clientePremium) { ... }
     * else if (valorCompra > 500) { ... }
     *
     * Cada condição analisa uma informação diferente, então não
     * existe uma única expressão para o switch.
     *
     *
     * 4. POUCOS CAMINHOS
     *
     * Para apenas dois caminhos, um if / else costuma ser mais
     * simples.
     */


    /*
     * VANTAGENS
     * -------------------------------------------------------------
     * - Organiza decisões com muitos valores exatos.
     * - Evita repetir a mesma comparação várias vezes.
     * - Facilita a leitura de menus, códigos e categorias.
     * - Permite agrupar valores que executam o mesmo bloco.
     * - O default deixa claro o comportamento para valores
     *   inesperados.
     */


    /*
     * DESVANTAGENS
     * -------------------------------------------------------------
     * - Compara apenas igualdade, sem faixas de valores.
     * - Não aceita condições compostas.
     * - O switch tradicional não aceita long, float, double ou
     *   boolean.
     * - Esquecer um break causa fall-through sem nenhum aviso do
     *   compilador.
     * - Exige escrever break em cada case.
     */


    /*
     * SWITCH E ELSE IF
     * -------------------------------------------------------------
     * Considere um menu de atendimento:
     *
     * COM ELSE IF:
     *
     * if (opcao == 1) {
     *     System.out.println("Financeiro");
     * } else if (opcao == 2) {
     *     System.out.println("Suporte técnico");
     * } else if (opcao == 3) {
     *     System.out.println("Comercial");
     * } else {
     *     System.out.println("Opção inválida");
     * }
     *
     *
     * COM SWITCH:
     *
     * switch (opcao) {
     *     case 1:
     *         System.out.println("Financeiro");
     *         break;
     *     case 2:
     *         System.out.println("Suporte técnico");
     *         break;
     *     case 3:
     *         System.out.println("Comercial");
     *         break;
     *     default:
     *         System.out.println("Opção inválida");
     * }
     *
     *
     * As duas versões produzem o mesmo resultado.
     *
     * Porém, no switch fica mais evidente que:
     *
     * - toda a decisão depende da variável opcao;
     *
     * - cada caminho corresponde a um valor exato.
     *
     *
     * Já para classificar uma nota por faixas, o else if continua
     * sendo a escolha correta.
     *
     * Uma regra prática:
     *
     * VALORES EXATOS DE UMA VARIÁVEL → switch
     *
     * FAIXAS OU CONDIÇÕES DIFERENTES → else if
     */


    /*
     * BOAS PRÁTICAS
     * -------------------------------------------------------------
     *
     * 1. ESCREVA BREAK EM CADA CASE
     *
     * Inclusive no último case antes do default.
     *
     * Isso evita fall-through acidental quando novos cases forem
     * adicionados no futuro.
     *
     *
     * 2. INCLUA UM DEFAULT
     *
     * Mesmo quando você "tem certeza" de que todos os valores estão
     * cobertos, o default protege o programa contra valores
     * inesperados, como uma opção digitada incorretamente.
     *
     *
     * 3. DEIXE O DEFAULT POR ÚLTIMO
     *
     * O Java permite escrever o default em outra posição, mas
     * colocá-lo no final é a convenção e facilita a leitura.
     *
     *
     * 4. DEIXE CLARO QUANDO O FALL-THROUGH FOR PROPOSITAL
     *
     * Ao agrupar cases, deixe os cases agrupados vazios e juntos:
     *
     * case 1:
     * case 7:
     *     System.out.println("Fim de semana");
     *     break;
     *
     * Evite cases que executam instruções e depois "caem" de
     * propósito no próximo case, porque esse comportamento é
     * difícil de perceber na leitura.
     *
     *
     * 5. MANTENHA CADA CASE CURTO
     *
     * Se um case começar a ter muitas instruções, a lógica pode
     * ser separada em funções, assunto estudado mais adiante no
     * roadmap.
     */


    /*
     * ERROS MAIS COMUNS
     * -------------------------------------------------------------
     *
     * 1. ESQUECER O BREAK
     *
     * Exemplo:
     *
     * int opcao = 1;
     *
     * switch (opcao) {
     *     case 1:
     *         System.out.println("Consultar saldo");
     *     case 2:
     *         System.out.println("Realizar saque");
     *         break;
     *     case 3:
     *         System.out.println("Realizar depósito");
     *         break;
     * }
     *
     * Resultado:
     *
     * Consultar saldo
     * Realizar saque
     *
     * O usuário escolheu apenas consultar o saldo, mas o programa
     * também executou o saque.
     *
     * O código compila.
     *
     * O problema é de LÓGICA.
     */


    /*
     * 2. TENTAR USAR FAIXAS DE VALORES NO CASE
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * switch (nota) {
     *     case nota >= 9:
     *         System.out.println("Conceito A");
     *         break;
     * }
     *
     * O case precisa de um valor fixo, e não de uma condição.
     *
     * Para faixas de valores, utilize else if.
     */


    /*
     * 3. REPETIR O MESMO VALOR EM DOIS CASES
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * switch (opcao) {
     *     case 1:
     *         System.out.println("Financeiro");
     *         break;
     *     case 1:
     *         System.out.println("Suporte técnico");
     *         break;
     * }
     *
     * O compilador apresenta um erro semelhante a:
     *
     * duplicate case label
     *
     * Cada valor só pode aparecer em um case.
     */


    /*
     * 4. USAR UM TIPO NÃO ACEITO
     * -------------------------------------------------------------
     * Exemplo que não compila:
     *
     * boolean contaAtiva = true;
     *
     * switch (contaAtiva) {
     *     case true:
     *         System.out.println("Conta ativa");
     *         break;
     *     case false:
     *         System.out.println("Conta inativa");
     *         break;
     * }
     *
     * O switch tradicional não aceita boolean.
     *
     * Para dois caminhos baseados em verdadeiro/falso, utilize
     * if / else.
     */


    /*
     * 5. ESQUECER QUE STRING DIFERENCIA MAIÚSCULAS E MINÚSCULAS
     * -------------------------------------------------------------
     * Exemplo:
     *
     * String status = "pago";
     *
     * switch (status) {
     *     case "PAGO":
     *         System.out.println("Pagamento confirmado");
     *         break;
     *     default:
     *         System.out.println("Status desconhecido");
     * }
     *
     * Resultado:
     *
     * "Status desconhecido"
     *
     * Para o Java:
     *
     * "pago"
     *
     * e:
     *
     * "PAGO"
     *
     * são textos diferentes.
     */


    /*
     * ANALOGIA
     * -------------------------------------------------------------
     * Imagine o painel de um elevador.
     *
     * Você aperta um único botão: o número do andar.
     *
     * O elevador não pergunta:
     *
     * "É o andar 1? Não. É o andar 2? Não. É o andar 3?..."
     *
     * Ele vai DIRETAMENTE ao andar escolhido.
     *
     *
     * O switch funciona de forma parecida:
     *
     * - o botão apertado é a expressão do switch;
     *
     * - cada andar é um case;
     *
     * - o break é a porta abrindo e a viagem terminando;
     *
     * - o default é o aviso de "andar inexistente".
     *
     *
     * E o fall-through?
     *
     * É como um elevador sem freio: em vez de parar no andar
     * escolhido, ele passa também por todos os andares abaixo.
     */


    // -----------------------------------------------------
    // EXEMPLO PRÁTICO
    // -----------------------------------------------------

    public static void main(String[] args) {

        // -------------------------------------------------
        // EXEMPLO 1 - DIA DA SEMANA
        // -------------------------------------------------

        int diaSemana = 4;

        switch (diaSemana) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda-feira");
                break;
            case 3:
                System.out.println("Terça-feira");
                break;
            case 4:
                System.out.println("Quarta-feira");
                break;
            case 5:
                System.out.println("Quinta-feira");
                break;
            case 6:
                System.out.println("Sexta-feira");
                break;
            case 7:
                System.out.println("Sábado");
                break;
            default:
                System.out.println("Dia inválido");
        }

        /*
         * diaSemana vale 4.
         *
         * O Java vai diretamente ao:
         *
         * case 4
         *
         * Resultado:
         *
         * "Quarta-feira"
         *
         * O break encerra o switch.
         */


        // -------------------------------------------------
        // EXEMPLO 2 - MENU DE ATENDIMENTO
        // -------------------------------------------------

        int opcaoMenu = 2;

        switch (opcaoMenu) {
            case 1:
                System.out.println("Encaminhando para o Financeiro");
                break;
            case 2:
                System.out.println("Encaminhando para o Suporte técnico");
                break;
            case 3:
                System.out.println("Encaminhando para o Comercial");
                break;
            default:
                System.out.println("Opção inválida");
        }


        // -------------------------------------------------
        // EXEMPLO 3 - SWITCH COM CHAR
        // -------------------------------------------------

        char categoriaCliente = 'B';

        switch (categoriaCliente) {
            case 'A':
                System.out.println("Desconto de 15%");
                break;
            case 'B':
                System.out.println("Desconto de 10%");
                break;
            case 'C':
                System.out.println("Desconto de 5%");
                break;
            default:
                System.out.println("Categoria sem desconto");
        }

        /*
         * Com char, os valores dos cases são escritos entre aspas
         * simples:
         *
         * case 'A':
         */


        // -------------------------------------------------
        // EXEMPLO 4 - SWITCH COM STRING
        // -------------------------------------------------

        String statusPedido = "ENVIADO";

        switch (statusPedido) {
            case "PAGO":
                System.out.println("Pagamento confirmado");
                break;
            case "ENVIADO":
                System.out.println("Pedido a caminho");
                break;
            case "ENTREGUE":
                System.out.println("Pedido entregue");
                break;
            default:
                System.out.println("Status desconhecido");
        }

        /*
         * Com String, os valores dos cases são escritos entre aspas
         * duplas:
         *
         * case "ENVIADO":
         *
         * A comparação diferencia maiúsculas de minúsculas.
         */


        // -------------------------------------------------
        // EXEMPLO 5 - CASES AGRUPADOS
        // -------------------------------------------------

        int diaAtendimento = 7;

        switch (diaAtendimento) {
            case 1:
            case 7:
                System.out.println("Fim de semana: atendimento fechado");
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("Dia útil: atendimento aberto");
                break;
            default:
                System.out.println("Dia inválido");
        }

        /*
         * Os cases 1 e 7 executam o mesmo bloco.
         *
         * Os cases 2, 3, 4, 5 e 6 também.
         *
         * Aqui o fall-through é PROPOSITAL: os cases vazios "caem"
         * no bloco seguinte.
         */


        // -------------------------------------------------
        // EXEMPLO 6 - DEFAULT
        // -------------------------------------------------

        int mesInformado = 13;

        switch (mesInformado) {
            case 1:
                System.out.println("Janeiro");
                break;
            case 2:
                System.out.println("Fevereiro");
                break;
            case 3:
                System.out.println("Março");
                break;
            default:
                System.out.println("Mês não cadastrado neste exemplo");
        }

        /*
         * Não existe case 13.
         *
         * Portanto, o default é executado.
         */


        // -------------------------------------------------
        // EXEMPLO 7 - MESMA REGRA COM ELSE IF E COM SWITCH
        // -------------------------------------------------

        int codigoSetor = 3;

        if (codigoSetor == 1) {
            System.out.println("else if: Setor Financeiro");
        } else if (codigoSetor == 2) {
            System.out.println("else if: Setor de Suporte");
        } else if (codigoSetor == 3) {
            System.out.println("else if: Setor Comercial");
        } else {
            System.out.println("else if: Setor inválido");
        }

        switch (codigoSetor) {
            case 1:
                System.out.println("switch: Setor Financeiro");
                break;
            case 2:
                System.out.println("switch: Setor de Suporte");
                break;
            case 3:
                System.out.println("switch: Setor Comercial");
                break;
            default:
                System.out.println("switch: Setor inválido");
        }

        /*
         * As duas estruturas chegam ao mesmo resultado:
         *
         * "Setor Comercial"
         *
         * No switch, a variável codigoSetor aparece apenas uma vez.
         */


        // -------------------------------------------------
        // ✔ EXEMPLO CORRETO - BREAK EM CADA CASE
        // -------------------------------------------------

        int operacaoCaixa = 1;

        switch (operacaoCaixa) {
            case 1:
                System.out.println("Exemplo correto: Consultar saldo");
                break;
            case 2:
                System.out.println("Exemplo correto: Realizar saque");
                break;
            case 3:
                System.out.println("Exemplo correto: Realizar depósito");
                break;
            default:
                System.out.println("Exemplo correto: Operação inválida");
        }

        /*
         * Resultado:
         *
         * "Exemplo correto: Consultar saldo"
         *
         * Apenas a operação escolhida foi executada.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - SEM BREAK (FALL-THROUGH)
        // -------------------------------------------------

        int operacaoSemBreak = 1;

        switch (operacaoSemBreak) {
            case 1:
                System.out.println("Exemplo incorreto: Consultar saldo");
            case 2:
                System.out.println("Exemplo incorreto: Realizar saque");
            case 3:
                System.out.println("Exemplo incorreto: Realizar depósito");
            default:
                System.out.println("Exemplo incorreto: Operação inválida");
        }

        /*
         * O resultado será:
         *
         * Exemplo incorreto: Consultar saldo
         * Exemplo incorreto: Realizar saque
         * Exemplo incorreto: Realizar depósito
         * Exemplo incorreto: Operação inválida
         *
         * mesmo com a operação 1 escolhida.
         *
         * Por quê?
         *
         * O Java encontrou o case 1 e começou a executar a partir
         * dali.
         *
         * Como não existia nenhum break, ele continuou executando
         * TODOS os blocos abaixo, inclusive o default.
         *
         * Em um sistema real, o usuário que só queria consultar o
         * saldo teria um saque e um depósito executados.
         *
         * IMPORTANTE:
         *
         * O código é válido para o compilador.
         *
         * O erro está na lógica: faltou o break em cada case.
         */


        // -------------------------------------------------
        // ❌ EXEMPLO INCORRETO - STRING COM LETRAS DIFERENTES
        // -------------------------------------------------

        String statusDigitado = "pago";

        switch (statusDigitado) {
            case "PAGO":
                System.out.println("Exemplo incorreto: Pagamento confirmado");
                break;
            default:
                System.out.println("Exemplo incorreto: Status desconhecido");
        }

        /*
         * O resultado será:
         *
         * "Exemplo incorreto: Status desconhecido"
         *
         * "pago" e "PAGO" são textos diferentes para o Java.
         *
         * O valor da variável precisa estar escrito exatamente como
         * no case.
         */


        // -------------------------------------------------
        // ❌ EXEMPLOS QUE NÃO COMPILAM
        // -------------------------------------------------

        // switch (nota) { case nota >= 9: ... }
        // → o case exige um valor fixo, e não uma condição.

        // switch (opcao) { case 1: ... case 1: ... }
        // → valores repetidos geram "duplicate case label".

        // double preco = 10.0; switch (preco) { ... }
        // → o switch tradicional não aceita double.

        // boolean ativo = true; switch (ativo) { ... }
        // → o switch tradicional não aceita boolean.

        /*
         * As linhas acima estão comentadas de propósito.
         *
         * Se forem descomentadas e completadas, o programa NÃO
         * compila.
         */


        // -------------------------------------------------
        // EXEMPLO 8 - CONTINUIDADE DO PROGRAMA
        // -------------------------------------------------

        int formaPagamento = 3;

        switch (formaPagamento) {
            case 1:
                System.out.println("Pagamento via Pix");
                break;
            case 2:
                System.out.println("Pagamento via boleto");
                break;
            case 3:
                System.out.println("Pagamento via cartão de crédito");
                break;
            default:
                System.out.println("Forma de pagamento inválida");
        }

        System.out.println("Escolha da forma de pagamento concluída");

        /*
         * formaPagamento vale 3.
         *
         * Resultado:
         *
         * "Pagamento via cartão de crédito"
         *
         * O break encerra o switch e o programa continua:
         *
         * "Escolha da forma de pagamento concluída"
         */
    }


    /*
     * EXERCÍCIO
     * -------------------------------------------------------------
     * Crie um programa que exiba o nome do mês a partir do seu
     * número.
     *
     * Utilize:
     *
     * int mes = 5;
     *
     * Regras:
     *
     * 1 → "Janeiro"
     * 2 → "Fevereiro"
     * ...
     * 12 → "Dezembro"
     *
     * Qualquer outro valor:
     *
     * "Mês inválido"
     *
     *
     * Utilize:
     *
     * switch
     * case
     * break
     * default
     *
     *
     * Antes de executar, responda:
     *
     * 1 → Qual case será executado com mes = 5?
     *
     * 2 → O que aconteceria se você esquecesse o break no case 5?
     *
     * 3 → Qual bloco será executado com mes = 15?
     *
     * 4 → Seria possível usar switch para classificar o mês como
     *     "primeiro semestre" (1 a 6) e "segundo semestre" (7 a 12)?
     *     Como?
     *
     *
     * DESAFIO:
     *
     * Crie um programa que informe quantos dias tem um mês.
     *
     * Utilize:
     *
     * int mesDoAno = 4;
     *
     * Regras:
     *
     * Meses 1, 3, 5, 7, 8, 10 e 12 → "31 dias"
     *
     * Meses 4, 6, 9 e 11 → "30 dias"
     *
     * Mês 2 → "28 dias"
     *
     * Outro valor → "Mês inválido"
     *
     * Utilize cases agrupados.
     *
     * Antes de executar, tente prever o resultado para:
     *
     * mesDoAno = 4;
     *
     * mesDoAno = 12;
     *
     * mesDoAno = 2;
     */


    /*
     * CURIOSIDADES (opcional)
     * -------------------------------------------------------------
     * O fall-through foi herdado da linguagem C, que inspirou a
     * sintaxe do Java.
     *
     * Como esquecer o break é um erro muito comum, o Java 14
     * oficializou uma nova forma de escrever o switch, utilizando
     * seta (->):
     *
     * switch (dia) {
     *     case 1, 7 -> System.out.println("Fim de semana");
     *     case 2, 3, 4, 5, 6 -> System.out.println("Dia útil");
     *     default -> System.out.println("Dia inválido");
     * }
     *
     * Nessa forma:
     *
     * - não existe fall-through;
     *
     * - não é necessário escrever break;
     *
     * - vários valores podem ser separados por vírgula.
     *
     *
     * O switch também pode produzir um valor e guardá-lo em uma
     * variável, recurso chamado de switch expression.
     *
     * Esses recursos fazem parte das versões modernas do Java e
     * serão estudados no módulo de Recursos da Linguagem.
     */


    /*
     * RESUMO
     * -------------------------------------------------------------
     * O switch escolhe um caminho a partir do valor de uma única
     * variável ou expressão.
     *
     * Estrutura:
     *
     * switch (expressao) {
     *     case valor1:
     *         ...
     *         break;
     *     case valor2:
     *         ...
     *         break;
     *     default:
     *         ...
     * }
     *
     *
     * O Java:
     *
     * - avalia a expressão;
     *
     * - vai diretamente ao case com o valor igual;
     *
     * - executa a partir dali até encontrar um break;
     *
     * - executa o default se nenhum case corresponder.
     *
     *
     * Sem break, o Java continua executando os cases seguintes
     * (fall-through).
     *
     * Por isso:
     *
     * CADA CASE PRECISA DO SEU BREAK.
     *
     *
     * O fall-through só deve ser usado de propósito, para agrupar
     * valores que executam o mesmo bloco.
     *
     *
     * Escolhendo a estrutura:
     *
     * VALORES EXATOS DE UMA VARIÁVEL → switch
     *
     * FAIXAS OU CONDIÇÕES DIFERENTES → else if
     */


    /*
     * REFERÊNCIAS (opcional)
     * -------------------------------------------------------------
     * - Documentação oficial - The switch Statement:
     *   https://docs.oracle.com/javase/tutorial/java/nutsandbolts/switch.html
     *
     * - Java Language Specification - The switch Statement:
     *   https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html#jls-14.11
     *
     * - Documentação oficial - Switch Expressions:
     *   https://docs.oracle.com/en/java/javase/21/language/switch-expressions-and-statements.html
     */
}
