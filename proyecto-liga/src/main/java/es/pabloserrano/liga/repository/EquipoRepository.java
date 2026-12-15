package es.pabloserrano.liga.repository;

import es.pabloserrano.liga.modelo.Equipo;

import java.util.List;

/**
 * Lo que se puede hacer con los equipos guardados, sin decir dónde se guardan.
 * Cada formato (CSV, XML y BD) tiene su propia clase que cumple esta interfaz.
 *
 * No la cambies: el service la usa tal cual.
 */
public interface EquipoRepository {

    /**
     * Guarda un equipo nuevo y le da un id.
     * El id lo decide el repositorio: en CSV y XML es el id más alto que haya guardado + 1
     * (o 1 si todavía no hay ninguno), y en BD lo pone el AUTO_INCREMENT.
     * Además de devolver el id, se lo pone al objeto con e.setId(...).
     */
    int save(Equipo e);

    /** Devuelve el equipo con ese id, o null si no existe. */
    Equipo findById(int id);

    /** Devuelve todos los equipos. Si no hay ninguno, una lista vacía (nunca null). */
    List<Equipo> findAll();
}
