import java.util.Scanner;

public class Operaciones {
    private static final int MAX_RESERVAS = 10;
    private static final String[] clientes = new String[MAX_RESERVAS];
    private static final int[] horas = new int[MAX_RESERVAS];
    private static final int[] servicios = new int[MAX_RESERVAS];
    private static int contadorReservas = 0;

    public static void agendar(Scanner scanner) {
        if (contadorReservas >= MAX_RESERVAS) {
            System.out.println("No hay cupos disponibles; se alcanzó el máximo de reservas.");
            return;
        }

        String nombre;
        while (true) {
            System.out.print("Nombre del cliente: ");
            if (!scanner.hasNextLine()) {
                System.out.println("No se recibió un nombre. Reserva cancelada.");
                return;
            }
            nombre = scanner.nextLine();

            if (Validador.nombreValido(nombre)) {
                break;
            }
            System.out.println("Nombre no válido. No puede estar vacío.");
        }

        int hora;
        while (true) {
            Integer entrada = leerEntero(scanner, "Hora de la reserva (8-17): ");
            if (entrada == null) {
                System.out.println("No se recibió una hora. Reserva cancelada.");
                return;
            }
            hora = entrada;

            if (!Validador.horaValida(hora)) {
                System.out.println("Hora no válida. Debe estar entre 8 y 17.");
                continue;
            }
            if (horaOcupada(hora)) {
                System.out.println("Esa hora ya está reservada. Elige otra hora.");
                continue;
            }
            break;
        }

        System.out.println("Servicios disponibles:");
        System.out.println("1. Corte - $25000");
        System.out.println("2. Tinte - $60000");
        System.out.println("3. Manicure - $30000");

        int servicio;
        while (true) {
            Integer entrada = leerEntero(scanner, "Elige un servicio (1-3): ");
            if (entrada == null) {
                System.out.println("No se recibió un servicio. Reserva cancelada.");
                return;
            }
            servicio = entrada;

            if (Validador.servicioValido(servicio)) {
                break;
            }
            System.out.println("Servicio no válido. Elige 1, 2 o 3.");
        }

        clientes[contadorReservas] = nombre.trim();
        horas[contadorReservas] = hora;
        servicios[contadorReservas] = servicio;
        contadorReservas++;

        System.out.println("Reserva confirmada para " + nombre.trim() + " a las "
                + hora + ":00. Servicio: " + nombreServicio(servicio) + " - "
                + precioServicio(servicio) + ".");
    }

    private static Integer leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (!scanner.hasNextLine()) {
                return null;
            }

            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Introduce un número entero.");
            }
        }
    }

    private static boolean horaOcupada(int hora) {
        for (int i = 0; i < contadorReservas; i++) {
            if (horas[i] == hora) {
                return true;
            }
        }
        return false;
    }

    private static String nombreServicio(int servicio) {
        switch (servicio) {
            case 1:
                return "Corte de cabello";
            case 2:
                return "Tinte";
            case 3:
                return "Manicure";
            default:
                return "Servicio desconocido";
        }
    }

    private static String precioServicio(int servicio) {
        return "$" + precioServicioEnPesos(servicio);
    }

    public static void listar() {
        if (contadorReservas == 0) {
            System.out.println("Aún no hay reservas.");
            return;
        }

        System.out.println("=== RESERVAS ===");
        for (int i = 0; i < contadorReservas; i++) {
            System.out.println("Reserva " + (i + 1));
            System.out.println("  Cliente: " + clientes[i]);
            System.out.println("  Hora: " + horas[i] + ":00");
            System.out.println("  Servicio: " + nombreServicio(servicios[i]));
        }
    }

    public static void cancelar(Scanner scanner) {
        if (contadorReservas == 0) {
            System.out.println("Aún no hay reservas para cancelar.");
            return;
        }

        listar();
        Integer numeroReserva = leerEntero(scanner, "Número de reserva a cancelar: ");
        if (numeroReserva == null) {
            System.out.println("No se recibió un número. No se canceló ninguna reserva.");
            return;
        }
        if (numeroReserva < 1 || numeroReserva > contadorReservas) {
            System.out.println("Número de reserva inválido. No se modificaron las reservas.");
            return;
        }

        int indice = numeroReserva - 1;
        String clienteCancelado = clientes[indice];
        int horaCancelada = horas[indice];

        for (int i = indice; i < contadorReservas - 1; i++) {
            clientes[i] = clientes[i + 1];
            horas[i] = horas[i + 1];
            servicios[i] = servicios[i + 1];
        }

        contadorReservas--;
        clientes[contadorReservas] = null;
        horas[contadorReservas] = 0;
        servicios[contadorReservas] = 0;

        System.out.println("Reserva de " + clienteCancelado + " a las "
                + horaCancelada + ":00 cancelada correctamente.");
    }

    public static void mostrarReporte() {
        reporte();
    }

    public static void reporte() {
        int total = 0;
        for (int i = 0; i < contadorReservas; i++) {
            total += precioServicioEnPesos(servicios[i]);
        }

        System.out.println("=== REPORTE ===");
        System.out.println("Reservas activas: " + contadorReservas);
        System.out.println("Total: $" + total);
    }

    private static int precioServicioEnPesos(int servicio) {
        switch (servicio) {
            case 1:
                return 25000;
            case 2:
                return 60000;
            case 3:
                return 30000;
            default:
                return 0;
        }
    }

}
