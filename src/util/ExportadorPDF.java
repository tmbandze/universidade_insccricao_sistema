package util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.io.FileOutputStream;
import java.util.List;

public class ExportadorPDF {

    public static void gerarRelatorioDistribuicao(List<Object[]> resumo, String caminho) throws Exception {
        Document doc = new Document();
        PdfWriter.getInstance(doc, new FileOutputStream(caminho));
        doc.open();

        Font tituloFonte = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
        Paragraph titulo = new Paragraph("Resumo da Distribuição de Candidatos", tituloFonte);
        titulo.setAlignment(Element.ALIGN_CENTER);
        titulo.setSpacingAfter(20);
        doc.add(titulo);

        PdfPTable tabela = new PdfPTable(2); // 2 colunas: Sala e Total
        tabela.setWidthPercentage(100);
        tabela.setWidths(new int[]{1, 1});

        tabela.addCell("Sala");
        tabela.addCell("Total de Candidatos");

        for (Object[] linha : resumo) {
            tabela.addCell(linha[0].toString());
            tabela.addCell(linha[1].toString());
        }

        doc.add(tabela);
        doc.close();
    }
}
