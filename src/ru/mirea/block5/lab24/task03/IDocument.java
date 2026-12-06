package ru.mirea.block5.lab24.task03;

import java.io.IOException;
import java.nio.file.Path;
public interface IDocument {
    String getContent();
    void setContent(String content);
    void save(Path path) throws IOException;
}
