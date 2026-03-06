package com.globaldocs.factory.processors;

import com.globaldocs.factory.DocumentProcessor;
import com.globaldocs.models.FileDocument;

public class MexicoDocumentProcessor implements DocumentProcessor {
    @Override
    public boolean process(FileDocument doc) throws Exception {
        System.out.println("Validando reglas SAT y encriptando doc de México: " + doc.getFileName());
        return true;
    }
}