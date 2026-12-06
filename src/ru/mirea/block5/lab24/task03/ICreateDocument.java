package ru.mirea.block5.lab24.task03;

import java.io.IOException;
import java.nio.file.Path;
public interface ICreateDocument {
    IDocument createNew();
    IDocument createOpen(Path path) throws IOException;
}
