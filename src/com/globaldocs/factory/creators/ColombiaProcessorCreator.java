package com.globaldocs.factory.creators;

import com.globaldocs.factory.ProcessorCreator;
import com.globaldocs.factory.DocumentProcessor;
import com.globaldocs.factory.processors.ColombiaDocumentProcessor; // Importa tu producto según donde lo tengas

public class ColombiaProcessorCreator extends ProcessorCreator {
    @Override
    protected DocumentProcessor createProcessor() {
        return new ColombiaDocumentProcessor();
    }
}

