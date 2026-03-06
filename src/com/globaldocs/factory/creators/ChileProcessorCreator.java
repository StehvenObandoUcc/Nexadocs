package com.globaldocs.factory.creators;

import com.globaldocs.factory.ProcessorCreator;
import com.globaldocs.factory.DocumentProcessor;
import com.globaldocs.factory.processors.ChileDocumentProcessor;

public class ChileProcessorCreator extends ProcessorCreator {
    @Override
    protected DocumentProcessor createProcessor() {
        return new ChileDocumentProcessor();
    }
}
