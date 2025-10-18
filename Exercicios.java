package exercicios;
import java.util.Scanner;

public class Exercicios {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\nMENU");
            System.out.println("1 - Subtração de dois números");
            System.out.println("2 - Divisão de dois números");
            System.out.println("3 - Média aritmética de 3 notas");
            System.out.println("4 - Desconto de 10% em um produto");
            System.out.println("5 - Salário com gratificação e imposto");
            System.out.println("6 - Salário com comissão sobre vendas");
            System.out.println("7 - Média ponderada");
            System.out.println("8 - Área de um triângulo");
            System.out.println("9 - Área de um quadrado");
            System.out.println("10 - Conversão de pés");
            System.out.println("11 - Idade em anos, meses, dias e semanas");
            System.out.println("12 - Preço final de um carro");
            System.out.println("13 - Salário a receber");
            System.out.println("14 - Conta de energia elétrica");
            System.out.println("15 - Conversão de Celsius para Fahrenheit");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1: {
                    System.out.print("Digite o 1º número: ");
                    double a1 = entrada.nextDouble();
                    System.out.print("Digite o 2º número: ");
                    double a2 = entrada.nextDouble();
                    double resul = a1 - a2;
                    System.out.println("Resultado da subtração: " + resul);
                    if (a1 < a2) {
                        System.out.println("O 1º número é menor que o segundo.");
                    }
                    break;
                }
                case 2: {
                    System.out.print("Digite o 1º número: ");
                    double b1 = entrada.nextDouble();
                    System.out.print("Digite o 2º número: ");
                    double b2 = entrada.nextDouble();
                    if (b2 == 0) {
                        System.out.println("Erro: divisão por zero não é permitida.");
                    } else {
                        double resul = b1 / b2;
                        System.out.println("Resultado da divisão: " + resul);
                    }
                    break;
                }
                case 3: {
                    System.out.print("Digite a 1ª nota: ");
                    double n1 = entrada.nextDouble();
                    System.out.print("Digite a 2ª nota: ");
                    double n2 = entrada.nextDouble();
                    System.out.print("Digite a 3ª nota: ");
                    double n3 = entrada.nextDouble();
                    double media = (n1 + n2 + n3) / 3;
                    System.out.println("Média aritmética: " + media);
                    break;
                }
                case 4: {
                    System.out.print("Digite o preço do produto: ");
                    double preco = entrada.nextDouble();
                    double novoPreco = preco - (preco * 0.10);
                    System.out.println("Novo valor com 10% de desconto: R$ " + novoPreco);
                    break;
                }
                case 5: {
                    System.out.print("Digite o salário base: ");
                    double salario = entrada.nextDouble();
                    double gratificacao = salario * 0.05;
                    double imposto = (salario + gratificacao) * 0.07;
                    double salarioFinal = salario + gratificacao - imposto;
                    System.out.println("Salário Final: R$ " + salarioFinal);
                    break;
                }
                case 6: {
                    System.out.print("Digite o salário fixo: ");
                    double salarioFixo = entrada.nextDouble();
                    System.out.print("Digite o valor das vendas: ");
                    double vendas = entrada.nextDouble();
                    double comissao = vendas * 0.04;
                    double salarioFinal = salarioFixo + comissao;
                    System.out.println("Comissão: R$ " + comissao);
                    System.out.println("Salário Final: R$ " + salarioFinal);
                    break;
                }
                case 7: {
                    System.out.print("Digite a 1ª nota: ");
                    double nota1 = entrada.nextDouble();
                    System.out.print("Digite o peso da 1ª nota: ");
                    double peso1 = entrada.nextDouble();
                    System.out.print("Digite a 2ª nota: ");
                    double nota2 = entrada.nextDouble();
                    System.out.print("Digite o peso da 2ª nota: ");
                    double peso2 = entrada.nextDouble();
                    System.out.print("Digite a 3ª nota: ");
                    double nota3 = entrada.nextDouble();
                    System.out.print("Digite o peso da 3ª nota: ");
                    double peso3 = entrada.nextDouble();
                    double mediaPonderada = (nota1 * peso1 + nota2 * peso2 + nota3 * peso3) / (peso1 + peso2 + peso3);
                    System.out.println("Média ponderada: " + mediaPonderada);
                    break;
                }
                case 8: {
                    System.out.print("Digite a base do triângulo: ");
                    double base = entrada.nextDouble();
                    System.out.print("Digite a altura do triângulo: ");
                    double altura = entrada.nextDouble();
                    double area = (base * altura) / 2;
                    System.out.println("Área do triângulo: " + area);
                    break;
                }
                case 9: {
                    System.out.print("Digite o lado do quadrado: ");
                    double lado = entrada.nextDouble();
                    double areaQuadrado = lado * lado;
                    System.out.println("Área do quadrado: " + areaQuadrado);
                    break;
                }
                case 10: {
                    System.out.print("Digite a medida em pés: ");
                    double pes = entrada.nextDouble();
                    double polegadas = pes * 12;
                    double jardas = pes / 3;
                    double milhas = jardas / 1760;
                    System.out.println("Polegadas: " + polegadas);
                    System.out.println("Jardas: " + jardas);
                    System.out.println("Milhas: " + milhas);
                    break;
                }
                case 11: {
                    System.out.print("Digite o ano de nascimento: ");
                    int nasc = entrada.nextInt();
                    System.out.print("Digite o ano atual: ");
                    int atual = entrada.nextInt();
                    int idadeAnos = atual - nasc;
                    System.out.println("Idade em anos: " + idadeAnos);
                    System.out.println("Idade em meses: " + idadeAnos * 12);
                    System.out.println("Idade em dias: " + idadeAnos * 365);
                    System.out.println("Idade em semanas: " + (idadeAnos * 365) / 7);
                    break;
                }
                case 12: {
                    System.out.print("Digite o preço de fábrica: ");
                    double precoFabrica = entrada.nextDouble();
                    System.out.print("Digite o percentual de lucro do distribuidor: ");
                    double percLucro = entrada.nextDouble();
                    System.out.print("Digite o percentual de impostos: ");
                    double percImposto = entrada.nextDouble();
                    double valorLucro = precoFabrica * (percLucro / 100);
                    double valorImposto = precoFabrica * (percImposto / 100);
                    double precoFinal = precoFabrica + valorLucro + valorImposto;
                    System.out.println("Lucro do distribuidor: R$ " + valorLucro);
                    System.out.println("Valor dos impostos: R$ " + valorImposto);
                    System.out.println("Preço final: R$ " + precoFinal);
                    break;
                }
                case 13: {
                    System.out.print("Digite o número de horas trabalhadas: ");
                    double horas = entrada.nextDouble();
                    System.out.print("Digite o salário mínimo: ");
                    double salMin = entrada.nextDouble();
                    double valorHora = salMin / 10;
                    double salarioBruto = horas * valorHora;
                    double imposto = salarioBruto * 0.03;
                    double salarioReceber = salarioBruto - imposto;
                    System.out.println("Salário final: R$ " + salarioReceber);
                    break;
                }
                case 14: {
                    System.out.print("Digite o salário mínimo: ");
                    double salarioMin = entrada.nextDouble();
                    System.out.print("Digite a quantidade de kWh consumidos: ");
                    double qntdKwh = entrada.nextDouble();
                    double valorKwh = salarioMin / 5;
                    double valorPagar = qntdKwh * valorKwh;
                    double valorComDesconto = valorPagar * 0.85;
                    System.out.println("Valor de cada kWh: R$ " + valorKwh);
                    System.out.println("Valor total a pagar: R$ " + valorPagar);
                    System.out.println("Valor com 15% de desconto: R$ " + valorComDesconto);
                    break;
                }
                case 15: {
                    System.out.print("Digite a temperatura em Celsius: ");
                    double celsius = entrada.nextDouble();
                    double fahrenheit = (9 * celsius / 5) + 32;
                    System.out.println("Temperatura em Fahrenheit: " + fahrenheit);
                    break;
                }
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        entrada.close();
    }
}
