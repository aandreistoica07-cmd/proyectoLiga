package es.pabloserrano.liga.repository.xml;

import es.pabloserrano.liga.modelo.Equipo;
import es.pabloserrano.liga.repository.EquipoRepository;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * FASE 4. Guarda los equipos en datos/equipos.xml usando DOM.
 *
 * <equipos>
 *     <equipo id="1">
 *         <nombre>Leones</nombre>
 *         <ciudad>Zaragoza</ciudad>
 *     </equipo>
 * </equipos>
 *
 * El id va como atributo de <equipo>; el nombre y la ciudad, como etiquetas hijas.
 *
 * Para abrir y guardar el fichero usa la clase XmlUtil, que ya está hecha:
 *     Document doc = XmlUtil.cargar(fichero, "equipos");   // si no hay fichero, te da uno vacío
 *     XmlUtil.guardar(doc, fichero);
 */
public class EquipoRepositoryXML implements EquipoRepository {

    private final File fichero = new File("datos", "equipos.xml");

    public EquipoRepositoryXML() {
        fichero.getParentFile().mkdirs();
    }

    /*
     * El id se calcula igual que en CSV.
     *
     * Después abre el documento con XmlUtil.cargar y monta el equipo:
     *   - crea la etiqueta <equipo> con createElement y ponle el id con setAttribute,
     *   - crea <nombre> y <ciudad>, mete el texto con setTextContent y cuélgalas de <equipo> con appendChild,
     *   - cuelga <equipo> de la raíz: doc.getDocumentElement().appendChild(...).
     *
     * Por último, guarda con XmlUtil.guardar y devuelve el id.
     */
    @Override
    public int save(Equipo e) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /* Igual que en CSV. */
    @Override
    public Equipo findById(int id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /*
     * Abre el documento con XmlUtil.cargar y pide todas las etiquetas <equipo>
     * con getElementsByTagName("equipo"). Recórrelas con un for.
     *
     * De cada una saca:
     *   - el id, que es un atributo:   el.getAttribute("id")
     *   - el nombre, que es una hija:  el.getElementsByTagName("nombre").item(0).getTextContent()
     */
    @Override
    public List<Equipo> findAll() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
