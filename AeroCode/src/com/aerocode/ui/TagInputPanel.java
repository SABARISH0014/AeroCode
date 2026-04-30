package com.aerocode.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class TagInputPanel extends JPanel {
    private JTextField inputField;
    private List<String> tags;

    public TagInputPanel() {
        tags = new ArrayList<>();
        setLayout(new FlowLayout(FlowLayout.LEFT, 5, 2)); // Left aligned, small gaps
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(2, 2, 2, 2)
        ));

        inputField = new JTextField(10);
        inputField.setBorder(null); // Hide text field border

        // Listen for Enter key or Comma
        inputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (e.getKeyChar() == ',' || e.getKeyChar() == '\n') {
                    e.consume(); // Prevent the comma/enter from being typed
                    addTag(inputField.getText());
                }
            }
        });

        add(inputField);
    }

    public void addTag(String tagText) {
        tagText = tagText.trim();
        // Prevent empty tags or duplicates
        if (!tagText.isEmpty() && !tags.contains(tagText)) {
            tags.add(tagText);

            TagPill pill = new TagPill(tagText);
            // Add the pill right before the input field
            add(pill, getComponentCount() - 1);

            inputField.setText("");
            revalidate();
            repaint();
        } else {
            inputField.setText(""); // Just clear it if duplicate
        }
    }

    // Compiles the tags back into a comma-separated string for saving
    public String getTagsString() {
        return String.join(", ", tags);
    }

    public void clearTags() {
        tags.clear();
        removeAll();
        add(inputField);
        inputField.setText("");
        revalidate();
        repaint();
    }

    // --- Inner Class for the GitHub-Style Pill ---
    private class TagPill extends JPanel {
        public TagPill(String text) {
            setLayout(new FlowLayout(FlowLayout.LEFT, 6, 2));
            setOpaque(false); // Make background transparent to show custom painting

            JLabel textLabel = new JLabel(text);
            textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            textLabel.setForeground(new Color(36, 41, 46)); // GitHub dark text

            JLabel closeLabel = new JLabel(" \u2715"); // Unicode 'x'
            closeLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
            closeLabel.setForeground(new Color(150, 150, 150));
            closeLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Hover effect for the 'x'
            closeLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) { closeLabel.setForeground(Color.RED); }
                @Override
                public void mouseExited(MouseEvent e) { closeLabel.setForeground(new Color(150, 150, 150)); }
                @Override
                public void mouseClicked(MouseEvent e) {
                    tags.remove(text);
                    TagInputPanel.this.remove(TagPill.this); // Remove from UI
                    TagInputPanel.this.revalidate();
                    TagInputPanel.this.repaint();
                }
            });

            add(textLabel);
            add(closeLabel);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // GitHub Pill Colors (Light Blue/Gray)
            g2.setColor(new Color(241, 248, 255));
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            g2.setColor(new Color(200, 225, 255)); // Subtle border
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

            g2.dispose();
            super.paintComponent(g);
        }
    }
}