# Gestor de Reservas

Aplicación de consola en Java para administrar las citas de Marta Peluquería. Permite agendar, consultar y cancelar reservas, y calcular un reporte de ingresos usando arreglos paralelos en memoria.

## Requisitos

- JDK 8 o posterior.
- Consola o terminal.

## Compilación

Desde la carpeta `src`:

```text
javac *.java
```

También se puede compilar desde la raíz del proyecto:

```text
javac -encoding UTF-8 src/*.java
```

## Ejecución

Después de compilar desde `src`, ejecuta:

```text
java App
```

Desde la raíz, si se compiló con el comando anterior:

```text
java -cp src App
```

## Funcionalidades

1. **Agendar reserva:** solicita nombre, hora entre 8 y 17 y servicio. Rechaza nombres vacíos, horas inválidas o ya ocupadas, servicios no disponibles y entradas numéricas incorrectas.
2. **Listar reservas:** muestra las citas activas en orden.
3. **Cancelar reserva:** valida el número seleccionado y compacta los arreglos para no dejar huecos. La hora cancelada queda disponible nuevamente.
4. **Reporte:** muestra el número de reservas activas y el total de sus servicios.
5. **Salir:** termina la aplicación.

Servicios y precios: Corte de cabello ($25000), Tinte ($60000) y Manicure ($30000). Las reservas se guardan en memoria y se pierden al cerrar el programa; se permiten hasta 10 reservas, una por cada hora disponible.
