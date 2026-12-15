package es.pabloserrano.liga.repository.bd;

import es.pabloserrano.liga.modelo.Jugador;
import es.pabloserrano.liga.repository.JugadorRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * FASE 5. Guarda los jugadores en la tabla jugador de MariaDB.
 * Cada jugador se une con su equipo mediante la clave ajena equipo_id.
 *
 * Abajo tienes leerFila, ya hecho, que convierte una fila del ResultSet en un Jugador.
 */
public class JugadorRepositoryBD implements JugadorRepository {

    private static final String COLUMNAS = "id, nombre, dorsal, posicion, edad, equipo_id";

    /* Igual que en EquipoRepositoryBD, con las 5 columnas (el id lo pone la BD). */
    @Override
    public int save(Jugador j) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Igual que en EquipoRepositoryBD, usando leerFila. */
    @Override
    public Jugador findById(int id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Igual que en EquipoRepositoryBD, usando leerFila. */
    @Override
    public List<Jugador> findAll() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * Aquí no hace falta leerlos todos y filtrar, como en los ficheros:
     * pídeselos ya filtrados a la base de datos con WHERE equipo_id = ?
     */
    @Override
    public List<Jugador> findByEquipoId(int equipoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * El traspaso son dos cambios que tienen que hacerse los dos o ninguno: una transacción.
     * Es el mismo patrón que la transferencia bancaria de los apuntes de la UD2.
     *
     *  1. Abre la conexión y llama a con.setAutoCommit(false). Desde ese momento nada se guarda
     *     de verdad hasta que hagas commit().
     *  2. Apunta el traspaso en el historial:
     *        INSERT INTO traspaso (jugador_id, equipo_origen_id, equipo_destino_id) VALUES (?, ?, ?)
     *  3. Mueve al jugador, pero solo si sigue en su equipo de origen:
     *        UPDATE jugador SET equipo_id = ? WHERE id = ? AND equipo_id = ?
     *  4. ¡Ojo! Si el UPDATE no encuentra al jugador NO salta ninguna excepción: simplemente
     *     devuelve 0. Si executeUpdate() no devuelve 1, haz con.rollback() para deshacer el paso 2
     *     y lanza una IllegalStateException.
     *  5. Si todo ha ido bien, con.commit().
     *  6. Si salta una SQLException a mitad, con.rollback() y lanza una IllegalStateException.
     */
    @Override
    public void traspasar(int jugadorId, int equipoOrigenId, int equipoDestinoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /** Convierte la fila en la que está el ResultSet en un objeto Jugador. */
    private Jugador leerFila(ResultSet rs) throws SQLException {
        return new Jugador(rs.getInt("id"), rs.getString("nombre"), rs.getInt("dorsal"),
                rs.getString("posicion"), rs.getInt("edad"), rs.getInt("equipo_id"));
    }
}
