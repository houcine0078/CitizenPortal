package com.example.citizenportal.workflow_engine.worker;

import com.lowagie.text.Document;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import io.camunda.zeebe.spring.client.annotation.Variable;
import org.springframework.stereotype.Component;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Map;

@Component
public class PdfGenerationWorker {

    @JobWorker(type = "generate-pdf")
    public Map generateCertificate(
            @Variable String cin,
            @Variable String fullName,
            @Variable String address,
            @Variable String city) throws Exception {

        Path outputDir = Path.of("generated-certificates");
        Files.createDirectories(outputDir);
        Path pdfPath = outputDir.resolve("residence_" + cin + ".pdf");

        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(pdfPath.toFile()));
        document.open();
        document.add(new Paragraph("ROYAUME DU MAROC - CERTIFICAT DE RESIDENCE",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16)));
        document.add(new Paragraph("\nDate : " + LocalDate.now()));
        document.add(new Paragraph("Nom Complet : " + fullName));
        document.add(new Paragraph("CIN : " + cin));
        document.add(new Paragraph("Adresse : " + address + ", " + city));
        document.add(new Paragraph("\nStatut : Valide par le Moqadem et signe electroniquement par le Caid."));
        document.close();

        return Map.of(
                "certificateGenerated", true,
                "certificatePath", pdfPath.toAbsolutePath().toString()
        );
    }
}