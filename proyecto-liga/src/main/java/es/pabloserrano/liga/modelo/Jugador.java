package es.pabloserrano.liga.modelo;

/**
 * Jugador de la liga. Es el lado "N" de la relación 1-N:
 * cada jugador pertenece a un equipo a través de equipoId.
 */
public class Jugador {

    private int id;
    private String nombre;
    private int dorsal;
    private String posicion;
    private int edad;
    private int equipoId;

    /** Jugador nuevo: sin id ni equipo. El service le asigna el equipo al ficharlo. */
    public Jugador(String nombre, int dorsal, String posicion, int edad) {
        this.nombre = nombre;
        this.dorsal = dorsal;
        this.posicion = posicion;
        this.edad = edad;
    }

    /** Jugador leído del almacenamiento: ya tiene id y equipo. */
    public Jugador(int id, String nombre, int dorsal, String posicion, int edad, int equipoId) {
        this.id = id;
        this.nombre = nombre;
        this.dorsal = dorsal;
        this.posicion = posicion;
        this.edad = edad;
        this.equipoId = equipoId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getDorsal() { return dorsal; }
    public void setDorsal(int dorsal) { this.dorsal = dorsal; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public int getEquipoId() { return equipoId; }
    public void setEquipoId(int equipoId) { this.equipoId = equipoId; }

    @Override
    public String toString() {
        return "Jugador{id=" + id + ", nombre='" + nombre + "', dorsal=" + dorsal
                + ", posicion='" + posicion + "', edad=" + edad + ", equipoId=" + equipoId + "}";
    }
}
