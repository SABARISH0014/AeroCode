package com.aerocode.io;

import com.aerocode.model.Snippet;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {

    public static void saveSnippets(List<Snippet> snippets, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(snippets);
        } catch (IOException e) {
            System.err.println("Error saving snippets: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Snippet> loadSnippets(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Snippet>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading snippets: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}