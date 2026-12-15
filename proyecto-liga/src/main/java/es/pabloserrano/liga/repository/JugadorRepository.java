package es.pabloserrano.liga.repository;

import es.pabloserrano.liga.modelo.Jugador;

import java.util.List;

/**
 * Lo que se puede hacer con los jugadores guardados, sin decir dónde se guardan.
 * Cada formato (CSV, XML y BD) tiene su propia clase que cumple esta interfaz.
 *
 * No la cambies: el service la usa tal cual.
 */
public interface JugadorRepository {

    /** Guarda un jugador nuevo (que ya trae su equipoId) y le da un id, igual que con los equipos. */
    int save(Jugador j);

    /** Devuelve el jugador con ese id, o null si no existe. */
    Jugador findById(int id);

    /** Devuelve todos los jugadores. Si no hay ninguno, una lista vacía (nunca null). */
    List<Jugador> findAll();

    /** Devuelve los jugadores de un equipo. Si no tiene, una lista vacía (nunca null). */
    List<Jugador> findByEquipoId(int equipoId);

    /**
     * Cambia a un jugador de equipo y lo apunta en el historial de traspasos.
     * Solo funciona en BD, porque necesita una transacción: o se hacen las dos cosas o ninguna.
     * Si no se puede hacer, deshace lo que hubiera hecho y lanza IllegalStateException.
     *
     * En CSV y XML lanza UnsupportedOperationException.
     */
    void traspasar(int jugadorId, int equipoOrigenId, int equipoDestinoId);
}
