package com.globaldocs.models;

public class FileDocument {
    private String fileName;
    private FileFormat format;
    private DocumentCategory category;
    private Country originCountry;
    private byte[] content;

    public FileDocument(String fileName, FileFormat format, DocumentCategory category, Country originCountry) {
        this.fileName = fileName;
        this.format = format;
        this.category = category;
        this.originCountry = originCountry;
        this.content = new byte[0]; // Simulación del contenido
    }

    // Getters
    public String getFileName() { return fileName; }
    public FileFormat getFormat() { return format; }
    public DocumentCategory getCategory() { return category; }
    public Country getOriginCountry() { return originCountry; }
}
