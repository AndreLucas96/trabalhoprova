package questao5;

import java.util.Scanner;

public class ControleSilos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade total de silos a serem validados: ");
        int quantidadeSilos = scanner.nextInt();

        if (quantidadeSilos <= 0) {
            System.out.println("Erro: A quantidade de silos deve ser maior que zero. Encerrando o programa.");
            scanner.close();
            return;
        }

        double somaTemperaturas = 0.0;
        int silosEmAlerta = 0;
        double maiorTemperatura = Double.NEGATIVE_INFINITY;

        for (int i = 1; i <= quantidadeSilos; i++) {
            System.out.print("Digite a temperatura (°C) do silo " + i + ": ");
            double temperatura = scanner.nextDouble();

            somaTemperaturas += temperatura;

            if (temperatura > 30.0) {
                silosEmAlerta++;
            }

            if (temperatura > maiorTemperatura) {
                maiorTemperatura = temperatura;
            }
        }

        double temperaturaMedia = somaTemperaturas / quantidadeSilos;

        System.out.println("\n--- Relatório de Controle de Qualidade dos Silos ---");
        System.out.printf("Temperatura média dos silos: %.2f °C%n", temperaturaMedia);
        System.out.println("Quantidade de silos em estado de alerta (> 30°C): " + silosEmAlerta);
        System.out.printf("Maior temperatura registrada: %.2f °C%n", maiorTemperatura);

        scanner.close();
    }
}