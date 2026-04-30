package com.aerocode.util;

import javax.swing.JTextPane;

public interface SyntaxHighlighter {
    void highlight(JTextPane textPane, String text);
}