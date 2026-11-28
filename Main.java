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

        for (int i = 1; i <= 10; i++) {

            System.out.print("Transação " + i + "/10 - informe o valor (0 para pular, -999 para encerrar lote): ");
            double valor = sc.nextDouble();

            if (valor == -999.0) {
                System.out.println("O lote foi encerrado manualmente pelo operador!");
                break;
            }

            if (valor == 0.0) {
                ignoradasZero++;
                System.out.println("Transação ignorada!");
                continue;
            }

            if (valor < 0.0) {
                falhasInvalidas++;
                System.out.println("Erro!");
                continue;
            }

            if (falhasInvalidas == 3) {
                encerradoPorEmergencia = true;
                System.out.println("Bloqueio por excesso de transações inválidas");
                break;
            }

            if (valor > 0.0) {
                processadasOk++;
                totalAprovado += valor;
            }

            if (totalAprovado > 5000.0) {
                System.out.println("Teto atingido!");
                break;
            }
        }

        sc.close();
    }

}
