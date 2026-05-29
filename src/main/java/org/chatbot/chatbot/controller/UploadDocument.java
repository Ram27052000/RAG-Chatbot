package org.chatbot.chatbot.controller;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.ParagraphPdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.ai.document.Document;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/chatbot/api")
public class UploadDocument {

    @PostMapping("/fileupload")
    public String uploadDocument(@RequestParam  MultipartFile file){
        try {
            PagePdfDocumentReader pdfReader = new PagePdfDocumentReader(file.getResource(),
                    PdfDocumentReaderConfig.builder().
                            withPageTopMargin(0).
                            withPageExtractedTextFormatter(ExtractedTextFormatter.builder().withNumberOfBottomTextLinesToDelete(0).build())
                            .withPagesPerDocument(1).build());
            List<Document> documents = pdfReader.get();
            String allContent = documents.stream()
                    .map(Document::getText)
                    .collect(Collectors.joining("\n\n"));

            String cleanedContent = allContent.replaceAll(" +", " ");
            System.out.println("PDF values" + cleanedContent);
            return cleanedContent;
        }
        catch (Exception e) {
            System.out.println("Error while processing the PDF file: " + e.getMessage());
        }
        return "File Upload Successfully";
    }
}
