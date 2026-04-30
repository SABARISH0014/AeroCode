package com.aerocode.ui;

import com.aerocode.model.Snippet;
import com.aerocode.util.ThemeManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SnippetListRenderer extends JPanel implements ListCellRenderer<Snippet> {
    private JLabel titleLabel;
    private JLabel languageLabel;
    private JPanel tagsPanel;

    public SnippetListRenderer() {
        setLayout(new BorderLayout(5, 5));
        setBorder(new EmptyBorder(10, 10, 10, 10));
        setOpaque(true);

        titleLabel = new JLabel();
        titleLabel.setFont(ThemeManager.BOLD_FONT);

        languageLabel = new JLabel();
        languageLabel.setFont(ThemeManager.SMALL_FONT);
        // FIXED: Using the new GitHub muted text color instead of PRIMARY_BLUE
        languageLabel.setForeground(ThemeManager.GH_TEXT_MUTED);

        tagsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        tagsPanel.setOpaque(false);

        JPanel topHeader = new JPanel(new BorderLayout());
        topHeader.setOpaque(false);
        topHeader.add(titleLabel, BorderLayout.CENTER);
        topHeader.add(languageLabel, BorderLayout.EAST);

        add(topHeader, BorderLayout.NORTH);
        add(tagsPanel, BorderLayout.CENTER);
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends Snippet> list, Snippet snippet, int index, boolean isSelected, boolean cellHasFocus) {
        titleLabel.setText(snippet.getTitle());
        languageLabel.setText(snippet.getLanguage());

        // Render UI Pills for tags
        tagsPanel.removeAll();
        String[] tags = snippet.getTags().split(",");
        for (String tag : tags) {
            tag = tag.trim();
            if (tag.isEmpty()) continue;

            JLabel tagPill = new JLabel(tag);
            tagPill.setFont(new Font("Segoe UI", Font.PLAIN, 10));
            tagPill.setOpaque(true);
            tagPill.setBackground(ThemeManager.GH_BG_LIGHT);
            tagPill.setForeground(ThemeManager.GH_TEXT_MUTED);
            tagPill.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(ThemeManager.GH_BORDER, 1, true),
                    new EmptyBorder(2, 6, 2, 6)
            ));
            tagsPanel.add(tagPill);
        }

        if (isSelected) {
            // FIXED: Using a subtle GitHub blue for selection
            setBackground(new Color(234, 242, 255));
            titleLabel.setForeground(ThemeManager.GH_BLUE);
        } else {
            setBackground(ThemeManager.GH_WHITE);
            titleLabel.setForeground(ThemeManager.GH_TEXT_MAIN);
        }

        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.GH_BORDER),
                new EmptyBorder(10, 10, 10, 10)
        ));

        return this;
    }
}