package util;

import model.Libro;

import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.filechooser.FileSystemView;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

public class GenerarPDF {

    private static final float MARGIN = 50;
    private static final float ROW_HEIGHT = 20;
    private static final float TABLE_TOP_Y = 500;

    public static void generar(List<Libro> lista, String filtroTexto, boolean disponibles) {

        PDDocument doc = new PDDocument();

        try {
            PDPage page = new PDPage(PDRectangle.A4);
            doc.addPage(page);

            PDPageContentStream content = new PDPageContentStream(doc, page);

            float y = 750;

            // Logo
            try (InputStream is = GenerarPDF.class.getResourceAsStream("/images/logo.png")) {
                if (is != null) {
                    PDImageXObject logo = PDImageXObject.createFromByteArray(doc, is.readAllBytes(), "logo");
                    content.drawImage(logo, MARGIN, y - 50, 50, 50);
                }
            } catch (Exception e) {
                // logo opcional
            }

            // Encabezado
            content.beginText();
            content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 16);
            content.newLineAtOffset(MARGIN + 60, y);
            content.showText("Librería");
            content.endText();

            y -= 20;

            content.beginText();
            content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 14);
            content.newLineAtOffset(MARGIN + 60, y);
            content.showText("Reporte de Inventario");
            content.endText();

            y -= 20;

            String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());

            content.beginText();
            content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 10);
            content.newLineAtOffset(MARGIN + 60, y);
            content.showText("Fecha de generación: " + fecha);
            content.endText();

            // Resumen
            int totalTitulos = lista.size();
            int totalUnidades = 0;
            double valorTotal = 0;

            for (Libro l : lista) {
                totalUnidades += l.getStock();
                valorTotal += l.getPrecio() * l.getStock();
            }

            y -= 40;

            content.beginText();
            content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 11);
            content.newLineAtOffset(MARGIN, y);
            content.showText("Total de títulos: " + totalTitulos);
            content.newLineAtOffset(0, -15);
            content.showText("Total de unidades: " + totalUnidades);
            content.newLineAtOffset(0, -15);
            content.showText("Valor total: $" + String.format("%.2f", valorTotal));
            content.endText();

            // Filtros
            y -= 60;

            content.beginText();
            content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_OBLIQUE), 10);
            content.newLineAtOffset(MARGIN, y);
            content.showText("Filtros aplicados:");
            content.newLineAtOffset(0, -15);
            content.showText("Texto: " + (filtroTexto.isEmpty() ? "Ninguno" : filtroTexto));
            content.newLineAtOffset(0, -15);
            content.showText("Solo disponibles: " + (disponibles ? "Sí" : "No"));
            content.endText();

            // Tabla
            String[] headers = {"ISBN", "Título", "Autor", "Editorial", "Precio", "Stock", "Total"};
            float[] colWidths = {70, 100, 80, 80, 60, 50, 60};

            float currentY = TABLE_TOP_Y;

            // Cabecera
            currentY = drawTableRow(content, currentY, headers, colWidths, true);

            int pageNumber = 1;

            for (Libro l : lista) {

                if (currentY < 100) {  // espacio mínimo antes de nueva página
                    drawFooter(content);
                    drawPageNumber(content, pageNumber);

                    content.close();

                    // Nueva página
                    page = new PDPage(PDRectangle.A4);
                    doc.addPage(page);
                    content = new PDPageContentStream(doc, page);

                    pageNumber++;
                    currentY = 750;

                    // Cabecera en nueva página
                    currentY = drawTableRow(content, currentY, headers, colWidths, true);
                }

                String[] row = {
                    l.getIsbn(),
                    l.getTitulo(),
                    l.getAutor(),
                    l.getEditorial(),
                    String.format("%.2f", l.getPrecio()),
                    String.valueOf(l.getStock()),
                    String.format("%.2f", l.getPrecio() * l.getStock())
                };

                currentY = drawTableRow(content, currentY, row, colWidths, false);
            }

            // Pie y número de la última página
            drawFooter(content);
            drawPageNumber(content, pageNumber);

            content.close();

            // Guardar
            File desktopDir = FileSystemView.getFileSystemView().getHomeDirectory();
            File file = new File(desktopDir, "Reporte_Libreria_" + new SimpleDateFormat("yyyyMMdd_HHmm").format(new Date()) + ".pdf");
            doc.save(file);
            doc.close();

        } catch (IOException e) {
            throw new RuntimeException("Error al generar PDF", e);
        }
    }

    // Dibujar filas
    private static float drawTableRow(PDPageContentStream content, float y, String[] data,
            float[] widths, boolean isHeader) throws IOException {

        float fontSize = 8f;
        PDType1Font font = isHeader
                ? new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD)
                : new PDType1Font(Standard14Fonts.FontName.HELVETICA);

        float x = MARGIN;
        float maxRowHeight = ROW_HEIGHT;  // altura mínima

        // Primera pasada: calcular altura necesaria por fila
        for (int i = 0; i < data.length; i++) {
            String text = (data[i] != null ? data[i] : "").trim();
            float cellWidth = widths[i] - 4; // margen interno

            List<String> lines = wrapText(text, font, fontSize, cellWidth);
            float neededHeight = 8 + (lines.size() * 10f);

            maxRowHeight = Math.max(maxRowHeight, neededHeight);
        }

        // Segunda pasada: dibujar bordes y texto
        for (int i = 0; i < data.length; i++) {
            String text = (data[i] != null ? data[i] : "").trim();
            float cellWidth = widths[i] - 4;

            // Dibujar borde de la celda
            content.addRect(x, y - maxRowHeight, widths[i], maxRowHeight);
            content.stroke();

            if (!text.isEmpty()) {
                List<String> lines = wrapText(text, font, fontSize, cellWidth);

                // posición inicial del primer renglón (desde arriba de la celda)
                float textY = y - 8;  

                content.beginText();
                content.setFont(font, fontSize);
                content.newLineAtOffset(x + 2, textY);

                for (String line : lines) {
                    content.showText(line);
                    content.newLineAtOffset(0, -10);
                }
                content.endText();
            }

            x += widths[i];
        }

        return y - maxRowHeight;
    }

    // Dividir el texto en lineas
    private static List<String> wrapText(String text, PDType1Font font, float fontSize, float maxWidth) throws IOException {
        List<String> lines = new ArrayList<>();
        if (text.isEmpty()) {
            lines.add("");
            return lines;
        }

        String[] words = text.split("\\s+");
        StringBuilder currentLine = new StringBuilder();

        for (String word : words) {
            String testLine = currentLine.isEmpty() ? word : currentLine + " " + word;
            float width = (font.getStringWidth(testLine) / 1000f) * fontSize;

            if (width > maxWidth && !currentLine.isEmpty()) {
                lines.add(currentLine.toString());
                currentLine = new StringBuilder(word);
            } else {
                currentLine = new StringBuilder(testLine);
            }
        }

        if (!currentLine.isEmpty()) {
            lines.add(currentLine.toString());
        }

        return lines;
    }

    // Pie de pagina
    private static void drawFooter(PDPageContentStream content) throws IOException {

        content.beginText();
        content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_OBLIQUE), 8);
        content.newLineAtOffset(MARGIN, 50);
        content.showText("Este reporte fue generado automáticamente por el sistema.");
        content.endText();
    }

    // Numero de pagina
    private static void drawPageNumber(PDPageContentStream content, int pageNumber) throws IOException {

        content.beginText();
        content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 8);
        content.newLineAtOffset(500, 20);
        content.showText("Página " + pageNumber);
        content.endText();
    }

}
