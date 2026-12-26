import java.util.Scanner;

public class Menu {
    public static void mostrarMenu() {
        System.out.println("=== MARTA PELUQUERÍA ===");
        System.out.println("1. Agendar reserva");
        System.out.println("2. Listar reservas");
        System.out.println("3. Cancelar reserva");
        System.out.println("4. Reporte");
        System.out.println("5. Salir");
    }

    public static int leerOpcion(Scanner sc) {
        while (true) {
            System.out.print("Elige una opción (1-5): ");

            if (!sc.hasNextLine()) {
                return 5;
            }

            String entrada = sc.nextLine().trim();
            try {
                int opcion = Integer.parseInt(entrada);
                if (Validador.esOpcionValida(opcion)) {
                    return opcion;
                }
            } catch (NumberFormatException e) {
            }

            System.out.println("Entrada no válida. Introduce un número del 1 al 5.");
        }
    }
}
