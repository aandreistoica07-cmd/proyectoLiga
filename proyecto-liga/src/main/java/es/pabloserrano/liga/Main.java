package es.pabloserrano.liga;

import es.pabloserrano.liga.modelo.Equipo;
import es.pabloserrano.liga.modelo.Jugador;
import es.pabloserrano.liga.service.AppService;

import java.util.List;
import java.util.Scanner;

/**
 * CLASE YA HECHA. Menú para probar la aplicación a mano.
 *
 * Al arrancar pregunta en qué formato se guardan los datos. Para probar otro formato,
 * cierra la aplicación y vuelve a arrancarla: los datos que guardaste siguen ahí.
 */
public class Main {

    private static final Scanner teclado = new Scanner(System.in);
    private static AppService service;

    public static void main(String[] args) {
        String formato = elegirFormato();
        System.out.println("Guardando los datos en: " + formato.toUpperCase());

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción: ");
            try {
                switch (opcion) {
                    case 1 -> crearEquipo();
                    case 2 -> listarEquipos();
                    case 3 -> verEquipoConPlantilla();
                    case 4 -> ficharJugador();
                    case 5 -> buscarJugador();
                    case 6 -> mediaEdad();
                    case 7 -> equipoConMasJugadores();
                    case 8 -> traspasarJugador();
                    case 0 -> System.out.println("¡Hasta luego!");
                    default -> System.out.println("Esa opción no existe.");
                }
            } catch (IllegalArgumentException e) {
                // Una regla del service no se cumple: es un aviso, no un fallo del programa
                System.out.println("No se puede: " + e.getMessage());
            } catch (IllegalStateException e) {
                // La transacción del traspaso ha fallado y se ha deshecho
                System.out.println("Traspaso cancelado: " + e.getMessage());
            } catch (UnsupportedOperationException e) {
                // Un método que todavía no está hecho, o el traspaso fuera de BD
                System.out.println("No disponible: " + e.getMessage());
            } catch (RuntimeException e) {
                // Cualquier otro error (fichero, base de datos...)
                System.out.println("ERROR: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    // ------------------------------------------------------------------
    //  Arranque
    // ------------------------------------------------------------------

    /** Pregunta el formato hasta que el service se crea bien (por ejemplo, con XAMPP arrancado). */
    private static String elegirFormato() {
        while (true) {
            System.out.println("¿Dónde quieres guardar los datos?");
            System.out.println("  1. CSV");
            System.out.println("  2. XML");
            System.out.println("  3. Base de datos (MariaDB)");
            String formato = switch (leerEntero("Formato: ")) {
                case 1 -> "csv";
                case 2 -> "xml";
                case 3 -> "bd";
                default -> null;
            };
            if (formato == null) {
                System.out.println("Elige 1, 2 o 3.\n");
                continue;
            }
            try {
                service = new AppService(formato);
                return formato;
            } catch (RuntimeException e) {
                System.out.println("No se puede arrancar: " + e.getMessage() + "\n");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("========== LIGA ==========");
        System.out.println(" 1. Crear equipo");
        System.out.println(" 2. Listar equipos");
        System.out.println(" 3. Ver un equipo con su plantilla");
        System.out.println(" 4. Fichar jugador");
        System.out.println(" 5. Buscar jugador");
        System.out.println(" 6. Media de edad de un equipo");
        System.out.println(" 7. Equipo con más jugadores");
        System.out.println(" 8. Traspasar jugador (solo BD)");
        System.out.println(" 0. Salir");
    }

    // ------------------------------------------------------------------
    //  Opciones del menú
    // ------------------------------------------------------------------

    private static void crearEquipo() {
        String nombre = leerTexto("Nombre: ");
        String ciudad = leerTexto("Ciudad: ");
        int id = service.crearEquipo(new Equipo(nombre, ciudad));
        System.out.println("Equipo creado con id " + id);
    }

    private static void listarEquipos() {
        List<Equipo> equipos = service.listarEquipos();
        if (equipos.isEmpty()) {
            System.out.println("Todavía no hay equipos.");
        }
        for (Equipo e : equipos) {
            System.out.println("  " + e.getId() + " - " + e.getNombre() + " (" + e.getCiudad() + ")");
        }
    }

    private static void verEquipoConPlantilla() {
        Equipo e = service.getEquipoConPlantilla(leerEntero("Id del equipo: "));
        if (e == null) {
            System.out.println("No existe ese equipo.");
            return;
        }
        System.out.println(e.getNombre() + " (" + e.getCiudad() + ") - "
                + e.getJugadores().size() + "/" + AppService.PLANTILLA_MAX + " jugadores");
        for (Jugador j : e.getJugadores()) {
            System.out.println("  #" + j.getDorsal() + " " + j.getNombre() + ", " + j.getPosicion()
                    + ", " + j.getEdad() + " años (id " + j.getId() + ")");
        }
    }

    private static void ficharJugador() {
        int equipoId = leerEntero("Id del equipo: ");
        String nombre = leerTexto("Nombre: ");
        int dorsal = leerEntero("Dorsal: ");
        String posicion = leerTexto("Posición: ");
        int edad = leerEntero("Edad: ");
        int id = service.ficharJugador(new Jugador(nombre, dorsal, posicion, edad), equipoId);
        System.out.println("Jugador fichado con id " + id);
    }

    private static void buscarJugador() {
        Jugador j = service.buscarJugador(leerEntero("Id del jugador: "));
        if (j == null) {
            System.out.println("No existe ese jugador.");
        } else {
            System.out.println("  " + j);
        }
    }

    private static void mediaEdad() {
        double media = service.mediaEdadEquipo(leerEntero("Id del equipo: "));
        System.out.printf("Media de edad: %.1f años%n", media);
    }

    private static void equipoConMasJugadores() {
        Equipo e = service.equipoConMasJugadores();
        System.out.println(e == null ? "Todavía no hay equipos." : "El equipo con más jugadores es " + e.getNombre());
    }

    private static void traspasarJugador() {
        int jugadorId = leerEntero("Id del jugador: ");
        int equipoId = leerEntero("Id del equipo destino: ");
        service.traspasarJugador(jugadorId, equipoId);
        System.out.println("Traspaso hecho.");
    }

    // ------------------------------------------------------------------
    //  Lectura de teclado
    // ------------------------------------------------------------------

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine();
    }

    /** Pide un número hasta que se escribe uno válido. */
    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje).trim());
            } catch (NumberFormatException e) {
                System.out.println("Escribe un número.");
            }
        }
    }
}
