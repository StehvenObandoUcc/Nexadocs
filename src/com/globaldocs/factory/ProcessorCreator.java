package com.globaldocs.factory;
import com.globaldocs.models.FileDocument;

public abstract class ProcessorCreator {

    protected abstract DocumentProcessor createProcessor();

    public boolean executeProcessing(FileDocument doc) throws Exception {
        DocumentProcessor processor = createProcessor();
        return processor.process(doc);
    }
}
