package ru.mirea.block5.lab24.task03;

import java.io.IOException;
import java.nio.file.*;
public class TextDocument implements IDocument {
    private String content;
    public TextDocument(String content) { this.content = content; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content=content; }
    public void save(Path path) throws IOException { Files.writeString(path, content); }
}
