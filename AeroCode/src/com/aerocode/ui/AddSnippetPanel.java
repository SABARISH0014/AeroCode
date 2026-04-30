package com.aerocode.ui;

import com.aerocode.model.Snippet;
import com.aerocode.service.SnippetManager;
import com.aerocode.util.ThemeManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AddSnippetPanel extends JPanel {

    private SnippetManager manager;
    private SearchPanel searchPanelRef;

    public AddSnippetPanel(SnippetManager manager, SearchPanel searchPanelRef) {
        this.manager = manager;
        this.searchPanelRef = searchPanelRef;

        setLayout(new BorderLayout(10, 10));
        setBackground(ThemeManager.GH_BG_LIGHT);
        setBorder(new EmptyBorder(10, 10, 10, 10));

        // --- GITHUB STYLE CONTENT BOX ---
        JPanel contentBox = new JPanel(new BorderLayout(10, 15));
        contentBox.setBackground(ThemeManager.GH_WHITE);
        contentBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.GH_BORDER),
                new EmptyBorder(20, 20, 20, 20)
        ));

        // --- TOP FORM PANEL ---
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 5, 15));
        formPanel.setBackground(ThemeManager.GH_WHITE);

        JComboBox<String> titleCombo = new JComboBox<>();
        titleCombo.setEditable(true);
        for (Snippet s : manager.getAllSnippets()) {
            titleCombo.addItem(s.getTitle());
        }
        titleCombo.setSelectedItem("");
        titleCombo.setFont(ThemeManager.MAIN_FONT);

        String[] languages = {"Java", "Python", "JavaScript", "HTML", "CSS", "SQL", "C++", "C#", "Plain Text"};
        JComboBox<String> langDropdown = new JComboBox<>(languages);
        langDropdown.setFont(ThemeManager.MAIN_FONT);

        TagInputPanel tagInputPanel = new TagInputPanel();

        formPanel.add(createLabel("Snippet Title (Type or select):"));
        formPanel.add(titleCombo);
        formPanel.add(createLabel("Language:"));
        formPanel.add(langDropdown);
        formPanel.add(createLabel("Tags (Type and press Enter/Comma):"));
        formPanel.add(tagInputPanel);

        // --- MAIN CODE EDITOR ---
        JTextArea codeInputArea = new JTextArea();
        codeInputArea.setFont(ThemeManager.CODE_FONT);
        codeInputArea.setBackground(ThemeManager.GH_BG_LIGHT);
        codeInputArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane codeScroll = new JScrollPane(codeInputArea);
        codeScroll.setBorder(BorderFactory.createLineBorder(ThemeManager.GH_BORDER));

        // --- BOTTOM BAR ---
        // Added Unicode Save Icon
        JButton saveBtn = new JButton("\uD83D\uDCBE Save Snippet");
        ThemeManager.stylePrimaryButton(saveBtn);

        saveBtn.addActionListener(e -> {
            String selectedTitle = (String) titleCombo.getSelectedItem();
            if (selectedTitle == null || selectedTitle.trim().isEmpty() || codeInputArea.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title and Code are required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Snippet newSnippet = new Snippet(
                    selectedTitle,
                    (String) langDropdown.getSelectedItem(),
                    codeInputArea.getText(),
                    tagInputPanel.getTagsString()
            );

            manager.addSnippet(newSnippet);
            searchPanelRef.refreshList();

            boolean titleExists = false;
            for(int i=0; i<titleCombo.getItemCount(); i++) {
                if(titleCombo.getItemAt(i).equals(selectedTitle)) {
                    titleExists = true;
                    break;
                }
            }
            if(!titleExists) titleCombo.addItem(selectedTitle);

            titleCombo.setSelectedItem("");
            tagInputPanel.clearTags();
            codeInputArea.setText("");

            JOptionPane.showMessageDialog(this, "Snippet Saved Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 10));
        bottomPanel.setBackground(ThemeManager.GH_WHITE);
        bottomPanel.add(saveBtn);

        contentBox.add(formPanel, BorderLayout.NORTH);
        contentBox.add(codeScroll, BorderLayout.CENTER);
        contentBox.add(bottomPanel, BorderLayout.SOUTH);

        add(contentBox, BorderLayout.CENTER);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(ThemeManager.BOLD_FONT);
        label.setForeground(ThemeManager.GH_TEXT_MAIN);
        return label;
    }
}