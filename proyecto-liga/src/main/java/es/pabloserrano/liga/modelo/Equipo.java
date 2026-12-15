package es.pabloserrano.liga.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Equipo de la liga. Es el lado "1" de la relación 1-N.
 *
 * La lista de jugadores NO se guarda junto al equipo: cada jugador guarda el id
 * de su equipo (equipoId), igual que una clave ajena. La lista solo se rellena
 * en memoria cuando el service la necesita (getEquipoConPlantilla).
 */
public class Equipo {

    private int id;
    private String nombre;
    private String ciudad;
    private List<Jugador> jugadores = new ArrayList<>();

    /** Equipo nuevo: todavía no tiene id; se lo asigna el repositorio al guardarlo. */
    public Equipo(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    /** Equipo leído del almacenamiento: ya tiene id. */
    public Equipo(int id, String nombre, String ciudad) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public List<Jugador> getJugadores() { return jugadores; }
    public void setJugadores(List<Jugador> jugadores) { this.jugadores = jugadores; }

    @Override
    public String toString() {
        return "Equipo{id=" + id + ", nombre='" + nombre + "', ciudad='" + ciudad
                + "', jugadores=" + jugadores.size() + "}";
    }
}
