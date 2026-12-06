package ru.mirea.block5.lab24.task03;

import java.io.IOException;
import java.nio.file.*;
public class CreateTextDocument implements ICreateDocument {
    public IDocument createNew() { return new TextDocument(""); }
    public IDocument createOpen(Path path) throws IOException { return new TextDocument(Files.readString(path)); }
}
