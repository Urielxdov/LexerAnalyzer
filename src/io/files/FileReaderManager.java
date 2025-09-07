package io.files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderManager {
    private BufferedReader reader;
    private int currentLine = 0;

    public FileReaderManager(String filePath) throws IOException {
        this.reader = new BufferedReader(new FileReader(filePath));
    }

    public String nextLine() throws IOException {
        String line = reader.readLine();
        if (line != null) currentLine++;
        return line;
    }

    public int getCurrentLine() {
        return currentLine;
    }

    public void close() throws IOException {
        reader.close();
    }
}
