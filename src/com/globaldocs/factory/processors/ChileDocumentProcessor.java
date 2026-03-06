package com.globaldocs.factory.processors;

import com.globaldocs.factory.DocumentProcessor;
import com.globaldocs.models.FileDocument;

public class ChileDocumentProcessor implements DocumentProcessor {
    @Override
    public boolean process(FileDocument doc) throws Exception {
        if(doc.getFileName().contains("error")) {
            throw new Exception("Formato SII inválido para el archivo: " + doc.getFileName());
        }
        System.out.println("Validando reglas SII y encriptando doc de Chile: " + doc.getFileName());
        return true;
    }
}
