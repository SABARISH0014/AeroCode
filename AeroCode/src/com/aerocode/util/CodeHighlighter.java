package com.aerocode.util;

import javax.swing.JTextPane;
import javax.swing.text.*;
import java.util.HashMap;
import java.util.Map;

public class CodeHighlighter implements SyntaxHighlighter {

    private final Map<String, String[]> languageKeywords = new HashMap<>();

    public CodeHighlighter() {
        // Define keywords for multiple languages
        languageKeywords.put("Java", new String[]{"public", "private", "protected", "class", "interface", "void", "int", "String", "boolean", "static", "final", "new", "return", "if", "else", "for", "while", "try", "catch"});
        languageKeywords.put("Python", new String[]{"def", "class", "import", "from", "return", "if", "elif", "else", "for", "while", "try", "except", "True", "False", "None", "and", "or", "not", "in", "is"});
        languageKeywords.put("JavaScript", new String[]{"function", "const", "let", "var", "return", "if", "else", "for", "while", "try", "catch", "class", "import", "export", "default", "new", "this"});
        languageKeywords.put("SQL", new String[]{"SELECT", "FROM", "WHERE", "INSERT", "INTO", "VALUES", "UPDATE", "SET", "DELETE", "CREATE", "TABLE", "PRIMARY", "KEY", "JOIN", "ON", "AND", "OR"});
        languageKeywords.put("C++", new String[]{"int", "float", "double", "char", "void", "class", "public", "private", "protected", "return", "if", "else", "for", "while", "using", "namespace", "std", "include"});
    }

    @Override
    public void highlight(JTextPane textPane, String text) {
        // Required by interface, but we use the overloaded method below
    }

    // Overloaded method to accept language
    public void highlight(JTextPane textPane, String text, String language) {
        textPane.setText(text);
        StyledDocument doc = textPane.getStyledDocument();

        Style standardStyle = textPane.addStyle("Standard", null);
        // FIXED: Using the new GitHub dark text color
        StyleConstants.setForeground(standardStyle, ThemeManager.GH_TEXT_MAIN);

        Style keywordStyle = textPane.addStyle("Keyword", null);
        // FIXED: Using the new GitHub blue color
        StyleConstants.setForeground(keywordStyle, ThemeManager.GH_BLUE);
        StyleConstants.setBold(keywordStyle, true);

        // Reset to standard text
        doc.setCharacterAttributes(0, text.length(), standardStyle, true);

        // Apply highlighting if language is supported
        String[] keywords = languageKeywords.get(language);
        if (keywords != null) {
            for (String keyword : keywords) {
                int pos = 0;
                while ((pos = text.indexOf(keyword, pos)) >= 0) {
                    boolean startOk = (pos == 0) || !Character.isLetterOrDigit(text.charAt(pos - 1));
                    boolean endOk = (pos + keyword.length() == text.length()) || !Character.isLetterOrDigit(text.charAt(pos + keyword.length()));

                    if (startOk && endOk) {
                        doc.setCharacterAttributes(pos, keyword.length(), keywordStyle, false);
                    }
                    pos += keyword.length();
                }
            }
        }
    }
}