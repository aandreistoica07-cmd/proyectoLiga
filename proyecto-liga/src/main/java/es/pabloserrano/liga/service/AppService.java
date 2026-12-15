package es.pabloserrano.liga.service;

import es.pabloserrano.liga.modelo.Equipo;
import es.pabloserrano.liga.modelo.Jugador;
import es.pabloserrano.liga.repository.EquipoRepository;
import es.pabloserrano.liga.repository.JugadorRepository;
import es.pabloserrano.liga.repository.bd.BaseDatos;
import es.pabloserrano.liga.repository.bd.EquipoRepositoryBD;
import es.pabloserrano.liga.repository.bd.JugadorRepositoryBD;
import es.pabloserrano.liga.repository.csv.EquipoRepositoryCSV;
import es.pabloserrano.liga.repository.csv.JugadorRepositoryCSV;
import es.pabloserrano.liga.repository.xml.EquipoRepositoryXML;
import es.pabloserrano.liga.repository.xml.JugadorRepositoryXML;

import java.util.Comparator;
import java.util.List;

/**
 * El service de la aplicación. Aquí están las reglas de la liga.
 *
 * Fíjate en que solo el constructor sabe si los datos van a CSV, XML o BD.
 * El resto de métodos usan equipoRepo y jugadorRepo sin saber qué hay detrás,
 * y por eso funcionan igual con los tres formatos. Si en algún método escribes "csv" o "bd",
 * algo no va bien.
 *
 * Cuando algo no se puede hacer (un equipo que no existe, un dorsal repetido...),
 * lanza IllegalArgumentException con un mensaje que explique el motivo:
 *     throw new IllegalArgumentException("No existe el equipo " + equipoId);
 * El menú recoge esa excepción y enseña el mensaje.
 */
public class AppService {

    /** Cuántos jugadores puede tener como mucho un equipo. */
    public static final int PLANTILLA_MAX = 5;

    private final EquipoRepository equipoRepo;
    private final JugadorRepository jugadorRepo;

    /**
     * YA HECHO. Crea los repositorios del formato que se ha elegido al arrancar: "csv", "xml" o "bd".
     */
    public AppService(String formato) {
        switch (formato) {
            case "csv":
                equipoRepo = new EquipoRepositoryCSV();
                jugadorRepo = new JugadorRepositoryCSV();
                break;
            case "xml":
                equipoRepo = new EquipoRepositoryXML();
                jugadorRepo = new JugadorRepositoryXML();
                break;
            case "bd":
                BaseDatos.crearTablas(); // la primera vez crea las tablas; después ya existen
                equipoRepo = new EquipoRepositoryBD();
                jugadorRepo = new JugadorRepositoryBD();
                break;
            default:
                throw new IllegalArgumentException("Formato no válido: " + formato);
        }
    }

    // ---------------------------------------------------------------------
    //  Fase 1: equipos
    // ---------------------------------------------------------------------

    /* Comprueba los datos con validarEquipo y, si están bien, guarda el equipo. Devuelve su id. */
    public int crearEquipo(Equipo e) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Devuelve el equipo (sin sus jugadores), o null si no existe. Basta con llamar al repositorio. */
    public Equipo buscarEquipo(int id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Devuelve todos los equipos. */
    public List<Equipo> listarEquipos() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    // ---------------------------------------------------------------------
    //  Fase 2: jugadores y relación 1-N
    // ---------------------------------------------------------------------

    /*
     * Da de alta a un jugador nuevo en un equipo. Antes de guardarlo, comprueba con los métodos
     * de abajo que:
     *   - el equipo existe,
     *   - los datos del jugador son correctos,
     *   - al equipo le cabe un jugador más,
     *   - nadie del equipo lleva ya ese dorsal.
     *
     * Si todo está bien, ponle al jugador el id de su equipo (setEquipoId) y guárdalo.
     * Devuelve el id del jugador.
     */
    public int ficharJugador(Jugador j, int equipoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Devuelve el jugador, o null si no existe. */
    public Jugador buscarJugador(int id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * Devuelve el equipo con su lista de jugadores ya rellena, o null si no existe.
     *
     * Los equipos y los jugadores se guardan por separado, así que aquí es donde se juntan:
     * busca el equipo, pide sus jugadores con findByEquipoId y dáselos con setJugadores.
     */
    public Equipo getEquipoConPlantilla(int equipoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    // ---------------------------------------------------------------------
    //  Fase 3: consultas con streams
    // ---------------------------------------------------------------------

    /*
     * Media de edad de los jugadores de un equipo. Si no tiene jugadores, 0.
     *
     * Hazlo con un stream sobre los jugadores del equipo:
     *   - mapToInt para quedarte con la edad de cada uno,
     *   - average() para calcular la media,
     *   - orElse(0) para el caso de que no haya jugadores (entonces no hay media).
     */
    public double mediaEdadEquipo(int equipoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * El equipo con más jugadores. Si empatan, el primero. Si no hay equipos, null.
     *
     * Hazlo con un stream sobre todos los equipos y max(...). Para comparar los equipos
     * por su número de jugadores te sirve:
     *     Comparator.comparingInt(e -> jugadorRepo.findByEquipoId(e.getId()).size())
     * Termina con orElse(null) para el caso de que no haya equipos.
     */
    public Equipo equipoConMasJugadores() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    // ---------------------------------------------------------------------
    //  Fase 5: traspaso (solo BD)
    // ---------------------------------------------------------------------

    /*
     * Pasa a un jugador a otro equipo. Antes, comprueba que:
     *   - el jugador existe (si no, IllegalArgumentException),
     *   - el equipo destino existe,
     *   - el jugador no está ya en ese equipo,
     *   - al equipo destino le cabe un jugador más,
     *   - nadie del equipo destino lleva ya su dorsal.
     *
     * Fíjate en que casi todo son las mismas comprobaciones que en ficharJugador:
     * por eso están escritas en métodos aparte.
     *
     * Si todo está bien, llama a jugadorRepo.traspasar(jugadorId, equipoActual, equipoDestinoId).
     * El repositorio hace el traspaso dentro de una transacción.
     */
    public void traspasarJugador(int jugadorId, int equipoDestinoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    // ---------------------------------------------------------------------
    //  Comprobaciones. Cada una lanza IllegalArgumentException si algo no cuadra.
    //  Se escriben una vez y se usan donde hagan falta.
    // ---------------------------------------------------------------------

    /* El nombre y la ciudad del equipo no pueden ser null ni estar en blanco (isBlank). */
    private void validarEquipo(Equipo e) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * Los datos del jugador son correctos:
     *   - el nombre y la posición no pueden ser null ni estar en blanco,
     *   - el dorsal tiene que estar entre 1 y 99,
     *   - la edad mínima es 16 años.
     */
    private void validarJugador(Jugador j) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * El equipo está guardado: búscalo con el repositorio y, si no está, lanza la excepción.
     * No es lo mismo que validarEquipo: aquella mira los datos de un equipo nuevo,
     * y esta mira si un id existe en los datos guardados.
     */
    private void comprobarQueExisteEquipo(int equipoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Al equipo le cabe un jugador más: tiene menos de PLANTILLA_MAX jugadores. */
    private void comprobarHuecoEnPlantilla(int equipoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Nadie del equipo lleva ya ese dorsal. */
    private void comprobarDorsalLibre(int dorsal, int equipoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
