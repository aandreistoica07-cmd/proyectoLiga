package es.pabloserrano.liga.repository.bd;

import es.pabloserrano.liga.modelo.Equipo;
import es.pabloserrano.liga.repository.EquipoRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * FASE 5. Guarda los equipos en la tabla equipo de MariaDB.
 *
 * En todos los métodos: pide la conexión con BaseDatos.getConnection(), usa PreparedStatement
 * con ? para los valores y abre todo en un try-with-resources para que se cierre solo.
 * Si salta una SQLException, lánzala dentro de una RuntimeException.
 */
public class EquipoRepositoryBD implements EquipoRepository {

    /*
     * Haz un INSERT INTO equipo (nombre, ciudad) VALUES (?, ?).
     * El id no lo pones tú: lo genera el AUTO_INCREMENT.
     *
     * Para recuperarlo, prepara la sentencia así:
     *     con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
     * y, después del executeUpdate(), pídelo con ps.getGeneratedKeys(): es un ResultSet
     * con una sola fila. Haz next() y getInt(1).
     *
     * Pónselo al equipo con setId y devuélvelo.
     */
    @Override
    public int save(Equipo e) {
        String insertar = "INSERT INTO equipo (nombre, ciudad) VALUES (?, ?)";
        try (Connection con = BaseDatos.getConnection();
             PreparedStatement psinsertar = con.prepareStatement(insertar, Statement.RETURN_GENERATED_KEYS)) {
            psinsertar.setString(1, e.getNombre());
            psinsertar.setString(2, e.getCiudad());

            if (psinsertar.executeUpdate() != 1) {
                throw new SQLException("Error al insertar el equipo");
            }

            try (ResultSet rs = psinsertar.getGeneratedKeys()) {
                if (!rs.next()) {
                    throw new SQLException("No se generó el id del equipo");
                }
                int idGenerado = rs.getInt(1);
                e.setId(idGenerado);
                return idGenerado;
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }

    /*
     * SELECT ... WHERE id = ?
     * Si rs.next() da false es que no hay ninguna fila: el equipo no existe y devuelves null.
     */
    @Override
    public Equipo findById(int id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * SELECT ... ORDER BY id, y con un while (rs.next()) convierte cada fila en un Equipo.
     */
    @Override
    public List<Equipo> findAll() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
