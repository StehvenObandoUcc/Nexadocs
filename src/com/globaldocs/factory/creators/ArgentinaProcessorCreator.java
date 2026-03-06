package com.globaldocs.factory.creators;

import com.globaldocs.factory.ProcessorCreator;
import com.globaldocs.factory.DocumentProcessor;
import com.globaldocs.factory.processors.ArgentinaDocumentProcessor;

public class ArgentinaProcessorCreator extends ProcessorCreator {
    @Override
    protected DocumentProcessor createProcessor() {
        return new ArgentinaDocumentProcessor();
    }
}
