package util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.io.FileOutputStream;

public class GeradorPDF {

    public static void gerarFichaCandidato(String caminho, String nome, String apelido, String email, String telefone, String curso, String grupo, String faculdade) {
        Document doc = new Document();
        try {
            PdfWriter.getInstance(doc, new FileOutputStream(caminho));
            doc.open();

            Font tituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Paragraph titulo = new Paragraph("Ficha de Candidatura", tituloFont);
            titulo.setAlignment(Element.ALIGN_CENTER);
            doc.add(titulo);
            doc.add(new Paragraph(" ")); // espaço

            doc.add(new Paragraph("Nome: " + nome));
            doc.add(new Paragraph("Apelido: " + apelido));
            doc.add(new Paragraph("Email: " + email));
            doc.add(new Paragraph("Telefone: " + telefone));
            doc.add(new Paragraph("Curso: " + curso));
            doc.add(new Paragraph("Grupo: " + grupo));
            doc.add(new Paragraph("Faculdade: " + faculdade));

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            doc.close();
        }
    }
}
