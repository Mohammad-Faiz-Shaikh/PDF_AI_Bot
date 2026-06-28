package com.example.newbot.service;

import java.util.List;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentService {


private final VectorStore vectorStore;


public void processDocument(MultipartFile file)throws Exception {

PDDocument pdf =Loader.loadPDF(file.getBytes());
PDFTextStripper stripper =new PDFTextStripper();
String text =stripper.getText(pdf);
Document doc =new Document(text);
vectorStore.add(List.of(doc));
System.out.println("Document processed successfully");
}
}
