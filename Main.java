package processadorlotetransacoes;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int limiteTransacoes = 10;
        int processadasOk = 0;
        int ignoradasZero = 0;
        int falhasInvalidas = 0;
        double totalAprovado = 0.0;
        boolean encerradoPorEmergencia = false;
        final double TETO_APROVACAO = 5000.0;
        final int MAX_FALHAS = 3;

        for (int i = 1; i <= limiteTransacoes; i++) {

            System.out.print("Transação " + i + "/" + limiteTransacoes + " - informe o valor (0 para pular, -999 para encerrar lote): ");
            double valor = sc.nextDouble();

            if (valor == -999.0) {
                System.out.println("O lote foi encerrado manualmente pelo operador!");
                break;
            } else if (valor == 0.0) {
                ignoradasZero++;
                System.out.println("Transação ignorada!");
                continue;
            } else if (valor < 0.0) {
                falhasInvalidas++;

                if (falhasInvalidas == MAX_FALHAS) {
                    encerradoPorEmergencia = true;
                    System.out.println("Bloqueio por excesso de transações inválidas!");
                    break;
                }

                System.out.println("Erro!");
                continue;
            } else if (valor > 0.0) {
                processadasOk++;
                totalAprovado += valor;
            }

            if (totalAprovado >= TETO_APROVACAO) {
                System.out.println("Teto atingido!");
                break;
            }
        }

        System.out.println("\n===== RELATÓRIO FINAL =====");
        System.out.println("Transações aprovadas: " + processadasOk);
        System.out.println("Transações zeradas ignoradas: " + ignoradasZero);
        System.out.println("Transações inválidas registradas: " + falhasInvalidas);
        System.out.printf("Total aprovado: R$ %.2f%n", totalAprovado);
        System.out.println("Status por encerramento: " + encerradoPorEmergencia);

        sc.close();
    }

}
