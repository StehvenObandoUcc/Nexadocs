package com.globaldocs.factory.processors;
import com.globaldocs.factory.DocumentProcessor;
import com.globaldocs.models.FileDocument;

public class ColombiaDocumentProcessor implements DocumentProcessor {
    @Override
    public boolean process(FileDocument doc) throws Exception {
        if(doc.getFileName().contains("error")) {
            throw new Exception("Formato DIAN inválido para el archivo: " + doc.getFileName());
        }
        System.out.println("Validando reglas DIAN y encriptando doc de Colombia: " + doc.getFileName());
        return true;
    }
}