package reportes;

import java.awt.Color;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;
import modelo.Compra;
import org.openpdf.text.Chunk;
import org.openpdf.text.Document;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.FontFactory;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Phrase;
import org.openpdf.text.Rectangle;
import org.openpdf.text.pdf.PdfPCell;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;

public class reportePDF {
    private static final Color OSCURO = new Color(38, 43, 61);
    private static final Color BLANCO = (Color.WHITE);
    private static final Color ROJO = (Color.RED);
    private static final Font fTitulo = new Font(Font.HELVETICA, 20, Font.BOLD, ROJO);
    private static final Font fTotal = new Font(Font.HELVETICA, 13, Font.BOLD, OSCURO);
    private static final Font fNegrita = new Font(Font.HELVETICA, 11, Font.BOLD);
    private static final Font fNormal = new Font(Font.HELVETICA, 11);
    private static final Font fEnc = new Font(Font.HELVETICA, 11, Font.BOLD, Color.WHITE);
    private static final Font fFila = new Font(Font.HELVETICA, 10);
    
    public static void generar(Compra compra, String titulo) {
        if (compra == null) {
            JOptionPane.showMessageDialog(null, "No hay compra para generar la boleta.");
            return;
        }
        try {
            File archivo = File.createTempFile("boleta_", ".pdf");
            Document doc = new Document();
            PdfWriter.getInstance(doc, new FileOutputStream(archivo));
            doc.open();

            // Título
            Paragraph p = new Paragraph(titulo, fTitulo);
            p.setAlignment(Element.ALIGN_CENTER);
            p.setSpacingAfter(20);
            doc.add(p);

            // Cabecera
            PdfPTable cab = new PdfPTable(new float[]{6f, 2f});   // 1.ª columna 60 %, 2.ª columna 40 %
            cab.setWidthPercentage(100);                   // más angosta que la página
            cab.setSpacingAfter(15);
            agregarDato(cab, "N° Compra:", String.valueOf(compra.getNumserie()));
            agregarDato(cab, "Fecha:", String.valueOf(compra.getFechaCompra()));
            agregarDato(cab, "Proveedor:", compra.getProveedor().getNomEmpresa());
            agregarDato(cab, "RUC:", compra.getProveedor().getRuc());
            agregarDato(cab, "Tipo de pago:", compra.getTipoPago());
            agregarDato(cab, "Estado:", compra.getEstadoCompra());
            cab.setSpacingAfter(15);
            doc.add(cab);
            PdfPTable tabla = new PdfPTable(new float[]{2f, 4f, 2f, 1.8f, 1.8f, 2f});
            tabla.setWidthPercentage(100);
            tabla.addCell(celda("N° Serie", fEnc, OSCURO, Element.ALIGN_CENTER));
            tabla.addCell(celda("Nombre", fEnc, OSCURO, Element.ALIGN_CENTER));
            tabla.addCell(celda("Tipo", fEnc, OSCURO, Element.ALIGN_CENTER));
            tabla.addCell(celda("Precio", fEnc, OSCURO, Element.ALIGN_CENTER));
            tabla.addCell(celda("Cantidad", fEnc, OSCURO, Element.ALIGN_CENTER));
            tabla.addCell(celda("Sub Total", fEnc, OSCURO, Element.ALIGN_CENTER));
            TableModel m = compra.mostrar();
            for (int i = 0; i < m.getRowCount(); i++) 
           {
                tabla.addCell(celda(m.getValueAt(i, 0), fFila, 
                        BLANCO, Element.ALIGN_CENTER));
                tabla.addCell(celda(m.getValueAt(i, 1), fFila,
                        BLANCO, Element.ALIGN_CENTER));
                tabla.addCell(celda(m.getValueAt(i, 2), fFila,
                        BLANCO, Element.ALIGN_CENTER));
                tabla.addCell(celda(String.format("S/ %.2f",
                        m.getValueAt(i, 3)), fFila, BLANCO, 
                        Element.ALIGN_RIGHT));
                tabla.addCell(celda(m.getValueAt(i, 4), fFila, 
                        BLANCO, 
                        Element.ALIGN_RIGHT));
                tabla.addCell(celda(String.format("S/ %.2f",
                        m.getValueAt(i, 5)), fFila, 
                        BLANCO, Element.ALIGN_RIGHT));
            }
            doc.add(tabla);
            // Total (mostrar() ya lo calculó)
            Paragraph pt = new Paragraph(String.format("TOTAL: S/ %.2f", compra.getTotal()), fTotal);
            pt.setAlignment(Element.ALIGN_RIGHT);
            pt.setSpacingBefore(15);
            doc.add(pt);

            doc.close();
            Desktop.getDesktop().open(archivo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al crear el PDF: " + e.getMessage());
        }
    }

    // Crea una celda de la tabla en una línea
    private static PdfPCell celda(Object texto, Font fuente, Color fondo, int alineacion) {
        PdfPCell c = new PdfPCell(new Phrase(String.valueOf(texto), fuente));
        c.setBackgroundColor(fondo);
        c.setHorizontalAlignment(alineacion);
        c.setPadding(10);
        return c;
    }

    // Crea una celda "etiqueta: valor" para la cabecera
    private static void agregarDato(PdfPTable t, String etiqueta, String valor) {
        Phrase ph = new Phrase();
        ph.add(new Chunk(etiqueta + " ", fNegrita));
        ph.add(new Chunk(valor == null ? "" : valor, fNormal));
        PdfPCell c = new PdfPCell(ph);
        c.setBorder(Rectangle.NO_BORDER);
        c.setPaddingBottom(8);
        t.addCell(c);
    }
}