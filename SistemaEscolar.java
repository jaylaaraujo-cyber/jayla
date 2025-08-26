import java.util.Scanner;


public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

        System.out.println("=== Sistema Escolar ===");

        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        double mediaSemestre1 = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        double mediaSemestre2 = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        System.out.println("\n=== Resultados ===");

        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº bimestre: %.2f%n", (i + 1), mediasBimestrais[i]);
        }

        System.out.printf("Média do 1º semestre: %.2f%n", mediaSemestre1);
        System.out.printf("Média do 2º semestre: %.2f%n", mediaSemestre2);
        System.out.printf("Média final: %.2f%n", mediaFinal);

        scanner.close();
    }
}