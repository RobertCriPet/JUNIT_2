import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // 1. Inicialización
        DiasLluvia registro = new DiasLluvia();

        System.out.println("--- Registrando días ---");

        // 2. Probar registroDia
        // Enero (Trimestre 1)
        registro.registroDia(10, 1, true);
        registro.registroDia(15, 1, true);

        // Mayo (Trimestre 2)
        registro.registroDia(20, 5, true);
        registro.registroDia(21, 5, true);
        registro.registroDia(22, 5, true); // Este debería ser el trimestre ganador

        // Agosto (Trimestre 3)
        registro.registroDia(5, 8, false);

        // Diciembre (Trimestre 4)
        registro.registroDia(1, 12, true);

        // Probar error de fecha inválida (ej. 32 de enero)
        registro.registroDia(32, 1, false);

        System.out.println("\n--- Pruebas de Métodos ---");

        // 3. Probar consultaDia
        System.out.println("¿Llovió el 10 de enero?: " + registro.consultaDia(10, 1));
        System.out.println("¿Llovió el 5 de agosto?: " + registro.consultaDia(5, 8));
        System.out.println("Consulta de día no registrado (1 de marzo):");
        registro.consultaDia(1, 3);

        // 4. Probar contarDiasLluvia
        System.out.println("\nTotal de días de lluvia registrados: " + registro.contarDiasLluvia());

        // 5. Probar trimestreLluvioso
        // Según los datos: T1=2, T2=3, T3=0, T4=1. Debería salir el 2.
        System.out.println("Trimestre más lluvioso: " + registro.trimestreLLuvioso());

        // 6. Probar primerDiaLluvia
        // El primer día registrado con lluvia es el 10 de enero.
        System.out.println("Primer día del año con lluvia (nº de día): " + registro.primerDiaLluvia());
    }
}