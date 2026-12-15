package es.pabloserrano.liga.repository.xml;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

/**
 * CLASE YA HECHA. Abre y guarda los ficheros XML,
 * para que tú solo tengas que crear y leer elementos.
 */
public class XmlUtil {

    /**
     * Abre el fichero XML y devuelve su documento.
     * Si el fichero todavía no existe, crea un documento nuevo que solo tiene la etiqueta raíz
     * (por ejemplo <equipos></equipos>).
     */
    public static Document cargar(File fichero, String raiz) {
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            if (fichero.exists()) {
                Document doc = builder.parse(fichero);
                quitarEspacios(doc.getDocumentElement());
                return doc;
            }
            Document doc = builder.newDocument();
            doc.appendChild(doc.createElement(raiz));
            return doc;
        } catch (Exception e) {
            throw new RuntimeException("No se puede leer " + fichero + ": " + e.getMessage());
        }
    }

    /** Escribe el documento en el fichero, con sangría para que se lea bien. */
    public static void guardar(Document doc, File fichero) {
        try {
            Transformer t = TransformerFactory.newInstance().newTransformer();
            t.setOutputProperty(OutputKeys.INDENT, "yes");
            t.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            t.transform(new DOMSource(doc), new StreamResult(fichero));
        } catch (Exception e) {
            throw new RuntimeException("No se puede escribir en " + fichero + ": " + e.getMessage());
        }
    }

    /**
     * Quita los saltos de línea y espacios que hay entre etiquetas.
     * Si no se quitan, cada vez que se guarda el fichero aparecen más líneas en blanco.
     */
    private static void quitarEspacios(Node nodo) {
        NodeList hijos = nodo.getChildNodes();
        for (int i = hijos.getLength() - 1; i >= 0; i--) {
            Node hijo = hijos.item(i);
            if (hijo.getNodeType() == Node.TEXT_NODE && hijo.getTextContent().isBlank()) {
                nodo.removeChild(hijo);
            } else if (hijo.getNodeType() == Node.ELEMENT_NODE) {
                quitarEspacios(hijo);
            }
        }
    }
}
