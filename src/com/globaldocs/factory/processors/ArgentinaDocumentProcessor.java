package com.globaldocs.factory.processors;
// Paquete: com.globaldocs.factory.processors
import com.globaldocs.factory.DocumentProcessor;
import com.globaldocs.models.FileDocument;

public class ArgentinaDocumentProcessor implements DocumentProcessor {
    @Override
    public boolean process(FileDocument doc) throws Exception {
        if(doc.getFileName().contains("error")) {
            throw new Exception("Formato AFIP inválido para el archivo: " + doc.getFileName());
        }
        System.out.println("Validando reglas AFIP y encriptando doc de Argentina: " + doc.getFileName());
        return true;
    }
}
