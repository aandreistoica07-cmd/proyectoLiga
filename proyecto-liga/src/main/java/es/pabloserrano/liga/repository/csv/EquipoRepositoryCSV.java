package es.pabloserrano.liga.repository.csv;

import es.pabloserrano.liga.modelo.Equipo;
import es.pabloserrano.liga.repository.EquipoRepository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * FASE 1. Guarda los equipos en datos/equipos.csv
 *
 * La primera línea es la cabecera y después va un equipo por línea, separando con punto y coma:
 *
 *   id;nombre;ciudad
 *   1;Leones;Zaragoza
 *   2;Águilas;Huesca
 */
public class EquipoRepositoryCSV implements EquipoRepository {

    private static final String CABECERA = "id;nombre;ciudad";
    private final File fichero = new File("datos", "equipos.csv");

    public EquipoRepositoryCSV() {
        fichero.getParentFile().mkdirs(); // crea la carpeta datos si no existe
    }

    /*
     * Primero calcula el id: recorre findAll() y quédate con el más alto + 1 (si no hay ninguno, 1).
     * Pónselo al equipo con setId.
     *
     * Después añade una línea al final del fichero. Abre el FileWriter con true como segundo
     * parámetro: así escribe al final en vez de borrar lo que había. Si el fichero todavía
     * no existía, escribe antes la cabecera.
     *
     * Por último, devuelve el id.
     */
    @Override
    public int save(Equipo e) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * Recorre findAll() y devuelve el equipo que tenga ese id. Si no aparece, devuelve null.
     */
    @Override
    public Equipo findById(int id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * Si el fichero no existe todavía, devuelve la lista vacía (¡no null!).
     *
     * Si existe, léelo con un BufferedReader. La primera línea es la cabecera: léela y no la uses.
     * Cada una de las siguientes es un equipo: pártela con split(";"), convierte el id a int
     * y crea el objeto con new Equipo(id, nombre, ciudad).
     */
    @Override
    public List<Equipo> findAll() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
