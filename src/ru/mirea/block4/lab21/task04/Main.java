package ru.mirea.block4.lab21.task04;
import java.nio.file.*;
import java.util.*;
import java.io.IOException;
public class Main {
    static List<Path> listDirectory(Path dir) throws IOException {
        try (var stream = Files.list(dir)) { return stream.sorted().toList(); }
    }
    public static void main(String[] args) throws IOException {
        List<Path> files = listDirectory(Path.of(args.length == 0 ? "." : args[0]));
        for (int i=0;i<Math.min(5,files.size());i++) System.out.println(files.get(i));
    }
}
