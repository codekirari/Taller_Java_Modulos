import java.util.Scanner;

public class calculo_envios {

    // 1. Función: validarPeso(double peso)
    public static boolean validarPeso(double peso){
        return peso > 0 && peso <= 50.0;
    }

    // 2. Función: calcularTarifaBase(double peso)
    public static double calcularTarifaBase(double peso) {
        double tarifaBase = 0.0;

        if (peso > 0 && peso <= 1.0) {
            tarifaBase = 5.0;
        } else if (peso > 1.0 && peso <= 5.0) {
            tarifaBase = 10.0;
        } else if (peso > 5.0 && peso <= 20.0) {
            tarifaBase = 20.0;
        } else if (peso > 20.0 && peso <= 50.0) {
            tarifaBase = 50.0;
        }
        return tarifaBase;
    }

    // 3. Función: calcularRecargoDistancia(int km)
    public static double calcularRecargoDistancia(int km) {
        double recargo = 0.0;

        if (km < 10) {
            recargo = 0.0;
        } else if (km >= 10 && km <= 50) {
            recargo = 5.0;
        } else if (km > 50 && km <= 200) {
            recargo = 15.0;
        } else {
            recargo = 30.0;
        }
        return recargo;
    }

    // 4. Función: calcularRecargoTipo(String tipo)
    public static double calcularRecargoTipo(String tipo) {

        String tipoLower = tipo.toLowerCase();

        switch (tipoLower) {
            case "normal":
                return 0.0;
            case "express":
                return 15.0;
            case "prioritario":
                return 30.0;
            default:
                return -1.0;
        }
    }

    // Función Auxiliar: generarSeparador(int longitud)
    public static String generarSeparador(int longitud) {
        String separador = "";
        for (int i = 0; i < longitud; i++) {
            separador += "-";
        }
        return separador;
    }

    // 5. Función: generarResumen(...)
    public static String generarResumen(double tarifaBase, double recargoDistancia, double recargoTipo){
        double totalFinal = tarifaBase + recargoDistancia + recargoTipo;
        String separador = generarSeparador(30);

        String resumen = "";
        resumen += separador + "\n";
        resumen += "       CALCULO DE ENVÍO: RESUMEN\n";
        resumen += separador + "\n";
        resumen += String.format("  Tarifa Base (por peso):       %.2f USD\n", tarifaBase);
        resumen += String.format("  Recargo por Distancia:        %.2f USD\n", recargoDistancia);
        resumen += String.format("  Recargo por Tipo de Envío:    %.2f USD\n", recargoTipo);
        resumen += separador + "\n";
        resumen += String.format("  TOTAL FINAL A PAGAR:          %.2f USD\n", totalFinal);
        resumen += separador + "\n";

        return resumen;
    }
}