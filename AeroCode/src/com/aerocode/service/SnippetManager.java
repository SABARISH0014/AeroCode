package com.aerocode.service;

import com.aerocode.io.FileStorage;
import com.aerocode.model.Snippet;
import java.util.ArrayList;
import java.util.List;

public class SnippetManager {
    private static final String DATA_FILE = "snippets.dat";
    private List<Snippet> snippets;

    public SnippetManager() {
        snippets = FileStorage.loadSnippets(DATA_FILE);
    }

    public List<Snippet> getAllSnippets() {
        return snippets;
    }

    public void addSnippet(Snippet snippet) {
        snippets.add(snippet);
        FileStorage.saveSnippets(snippets, DATA_FILE); // Auto-saves immediately
    }

    public List<Snippet> searchSnippets(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return snippets;
        }

        List<Snippet> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();

        for (Snippet s : snippets) {
            if (s.getTitle().toLowerCase().contains(lowerKeyword) ||
                    s.getTags().toLowerCase().contains(lowerKeyword) ||
                    s.getLanguage().toLowerCase().contains(lowerKeyword)) {
                results.add(s);
            }
        }
        return results;
    }

    // Add this to the bottom of SnippetManager.java
    public void deleteSnippet(Snippet snippet) {
        snippets.remove(snippet);
        FileStorage.saveSnippets(snippets, DATA_FILE); // Auto-saves the deletion
    }
}