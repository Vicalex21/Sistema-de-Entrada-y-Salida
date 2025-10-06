/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import javax.swing.JTable;
import javax.swing.table.TableModel;
import java.io.FileOutputStream;
/**
 *
 * @author User M4
 */

public class ExportarPDF {
    
    public static void exportarTabla(JTable tabla, String nombreArchivo) {
        try {
            Document document = new Document();
            String ruta = "reportes/" + nombreArchivo + ".pdf"; // carpeta dentro del proyecto
            PdfWriter.getInstance(document, new FileOutputStream(ruta));
            document.open();

            // Título
            Paragraph titulo = new Paragraph("Reporte: " + nombreArchivo,
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.BLACK));
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);
            document.add(Chunk.NEWLINE);

            // Crear la tabla PDF con el mismo número de columnas que la JTable
            TableModel model = tabla.getModel();
            PdfPTable pdfTable = new PdfPTable(model.getColumnCount());

            // Encabezados
            for (int i = 0; i < model.getColumnCount(); i++) {
                pdfTable.addCell(new Phrase(model.getColumnName(i)));
            }

            // Filas
            for (int rows = 0; rows < model.getRowCount(); rows++) {
                for (int cols = 0; cols < model.getColumnCount(); cols++) {
                    Object value = model.getValueAt(rows, cols);
                    pdfTable.addCell(value != null ? value.toString() : "");
                }
            }

            document.add(pdfTable);
            document.close();

            System.out.println("PDF creado en: " + ruta);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
