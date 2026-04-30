package com.aerocode.service;

import com.aerocode.model.Snippet;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Exporter {
    public static void exportToFile(Snippet snippet, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("/*\n");
            writer.write(" * Title: " + snippet.getTitle() + "\n");
            writer.write(" * Language: " + snippet.getLanguage() + "\n");
            writer.write(" * Tags: " + snippet.getTags() + "\n");
            writer.write(" * Date: " + snippet.getCreatedAt() + "\n");
            writer.write(" */\n\n");
            writer.write(snippet.getCodeContent());
        }
    }
}