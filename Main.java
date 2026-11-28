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

        sc.close();
    }

}
