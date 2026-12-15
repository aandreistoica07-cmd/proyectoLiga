package es.pabloserrano.liga.repository.xml;

import es.pabloserrano.liga.modelo.Jugador;
import es.pabloserrano.liga.repository.JugadorRepository;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * FASE 4. Guarda los jugadores en datos/jugadores.xml usando DOM.
 *
 * <jugadores>
 *     <jugador id="1" equipoId="1">
 *         <nombre>Ana</nombre>
 *         <dorsal>10</dorsal>
 *         <posicion>Base</posicion>
 *         <edad>20</edad>
 *     </jugador>
 * </jugadores>
 *
 * El id y el equipoId van como atributos; el resto, como etiquetas hijas.
 * Abajo tienes dos métodos ya hechos (anadirHijo y texto) para no repetir código.
 */
public class JugadorRepositoryXML implements JugadorRepository {

    private final File fichero = new File("datos", "jugadores.xml");

    public JugadorRepositoryXML() {
        fichero.getParentFile().mkdirs();
    }

    /* Igual que en EquipoRepositoryXML. Usa anadirHijo para las cuatro etiquetas. */
    @Override
    public int save(Jugador j) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Igual que en EquipoRepositoryXML. */
    @Override
    public Jugador findById(int id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Igual que en EquipoRepositoryXML. Usa texto(el, "nombre") para leer cada etiqueta. */
    @Override
    public List<Jugador> findAll() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Igual que en CSV: lee todos y quédate con los de ese equipo. */
    @Override
    public List<Jugador> findByEquipoId(int equipoId) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public void traspasar(int jugadorId, int equipoOrigenId, int equipoDestinoId) {
        throw new UnsupportedOperationException("El traspaso solo está disponible en BD");
    }

    /** Crea <etiqueta>valor</etiqueta> y la mete dentro de padre. */
    private void anadirHijo(Document doc, Element padre, String etiqueta, String valor) {
        Element hijo = doc.createElement(etiqueta);
        hijo.setTextContent(valor);
        padre.appendChild(hijo);
    }

    /** Devuelve el texto que hay dentro de la etiqueta hija indicada. */
    private String texto(Element el, String etiqueta) {
        return el.getElementsByTagName(etiqueta).item(0).getTextContent();
    }
}
