public class Validador {
    public static boolean esOpcionValida(int opcion) {
        return opcion >= 1 && opcion <= 5;
    }

    public static boolean horaValida(int hora) {
        return hora >= 8 && hora <= 17;
    }

    public static boolean nombreValido(String nombre) {
        return nombre != null && nombre.trim().length() > 0;
    }

    public static boolean servicioValido(int servicio) {
        return servicio == 1 || servicio == 2 || servicio == 3;
    }
}
