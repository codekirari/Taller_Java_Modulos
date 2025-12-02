import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // pedir peso y validar
        double peso;
        do {
            System.out.print("Ingrese el peso del paquete (kg): ");
            peso = sc.nextDouble();

            if (!calculo_envios.validarPeso(peso)) {
                System.out.println("❌ Peso inválido. Debe ser mayor a 0 y hasta 50 kg.");
            }

        } while (!calculo_envios.validarPeso(peso));

        // pedir distancia
        System.out.print("Ingrese la distancia en km: ");
        int km = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // tipo de envio y validacion
        String tipo;
        double recargoTipo;
        do {
            System.out.print("Ingrese el tipo de envío (normal, express, prioritario): ");
            tipo = sc.nextLine();

            recargoTipo = calculo_envios.calcularRecargoTipo(tipo);

            if (recargoTipo == -1) {
                System.out.println("❌ Tipo no válido.");
            }

        } while (recargoTipo == -1);

        // calcular
        double tarifaBase = calculo_envios.calcularTarifaBase(peso);
        double recargoDist = calculo_envios.calcularRecargoDistancia(km);

        // 5. resumen final
        String resumen = calculo_envios.generarResumen(tarifaBase, recargoDist, recargoTipo);

        // 6. imprimir resultado
        System.out.println("\n" + resumen);

        sc.close();
    }
}
