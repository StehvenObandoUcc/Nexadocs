package com.globaldocs.factory;

import com.globaldocs.models.FileDocument;

public interface DocumentProcessor {
    boolean process(FileDocument doc) throws Exception;
}
