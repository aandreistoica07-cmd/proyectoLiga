package es.pabloserrano.liga.repository.csv;

import es.pabloserrano.liga.modelo.Jugador;
import es.pabloserrano.liga.repository.JugadorRepository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * FASE 2. Guarda los jugadores en datos/jugadores.csv
 *
 * Funciona igual que EquipoRepositoryCSV, pero con más columnas: úsalo de modelo.
 * La última columna es el id del equipo del jugador: es lo que une cada jugador con su equipo,
 * igual que una clave ajena en una base de datos.
 *
 *   id;nombre;dorsal;posicion;edad;equipoId
 *   1;Ana;10;Base;20;1
 */
public class JugadorRepositoryCSV implements JugadorRepository {

    private static final String CABECERA = "id;nombre;dorsal;posicion;edad;equipoId";
    private final File fichero = new File("datos", "jugadores.csv");

    public JugadorRepositoryCSV() {
        fichero.getParentFile().mkdirs();
    }

    /* Igual que en EquipoRepositoryCSV, escribiendo las 6 columnas. */
    @Override
    public int save(Jugador j) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Igual que en EquipoRepositoryCSV. */
    @Override
    public Jugador findById(int id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Igual que en EquipoRepositoryCSV. Usa el constructor de Jugador que recibe los 6 datos. */
    @Override
    public List<Jugador> findAll() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * Lee todos los jugadores y devuelve en una lista nueva solo los que tienen ese equipoId.
     */
    @Override
    public List<Jugador> findByEquipoId(int equipoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public void traspasar(int jugadorId, int equipoOrigenId, int equipoDestinoId) {
        // En un fichero no hay transacciones, así que el traspaso solo se hace en BD
        throw new UnsupportedOperationException("El traspaso solo está disponible en BD");
    }
}
