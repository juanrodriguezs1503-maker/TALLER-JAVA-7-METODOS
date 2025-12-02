import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el peso del paquete : ");
        double peso = scanner.nextDouble();

        System.out.print("Ingrese la distancia : ");
        int km = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Tipo de envío (normal / express / prioritario): ");
        String tipo = scanner.nextLine();


        int tarifaBase = moduloCalculoEnvios.calcularTarifaBase(peso);
        double recargoDistancia = moduloCalculoEnvios.calcularRecargoDistancia(km);
        int recargoTipo = moduloCalculoEnvios.calcularRecargoTipo(tipo);


        String resumen = moduloCalculoEnvios.generarResumen(
                tarifaBase,
                recargoDistancia,
                recargoTipo
        );

        System.out.println("\n--- RESUMEN DEL ENVÍO ---");
        System.out.println(resumen);
    }
}
