package com.aerocode.ui;

import com.aerocode.model.Snippet;
import com.aerocode.service.Exporter;
import com.aerocode.service.SnippetManager;
import com.aerocode.util.CodeHighlighter;
import com.aerocode.util.SyntaxHighlighter;
import com.aerocode.util.ThemeManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class SearchPanel extends JPanel {

    private SnippetManager manager;
    private DefaultListModel<Snippet> listModel;
    private JList<Snippet> snippetList;
    private JTextPane codeDisplayArea;
    private SyntaxHighlighter codeHighlighter;

    public SearchPanel(SnippetManager manager) {
        this.manager = manager;
        this.codeHighlighter = new CodeHighlighter();

        setLayout(new BorderLayout(10, 10));
        setBackground(ThemeManager.GH_BG_LIGHT);

        // --- TOP SEARCH BAR ---
        JPanel topPanel = new JPanel(new BorderLayout(10, 0));
        topPanel.setBackground(ThemeManager.GH_BG_LIGHT);
        topPanel.setBorder(new EmptyBorder(0, 0, 10, 0));

        JTextField searchField = new JTextField();
        ThemeManager.styleTextField(searchField);

        // Added Unicode Search Icon
        JButton searchBtn = new JButton("\uD83D\uDD0D Search");
        ThemeManager.styleSecondaryButton(searchBtn);

        searchBtn.addActionListener(e -> {
            List<Snippet> results = manager.searchSnippets(searchField.getText());
            listModel.clear();
            for (Snippet s : results) listModel.addElement(s);
        });

        JLabel searchLabel = new JLabel("Search Tags/Title: ");
        searchLabel.setFont(ThemeManager.BOLD_FONT);
        searchLabel.setForeground(ThemeManager.GH_TEXT_MAIN);

        topPanel.add(searchLabel, BorderLayout.WEST);
        topPanel.add(searchField, BorderLayout.CENTER);
        topPanel.add(searchBtn, BorderLayout.EAST);

        // --- SIDEBAR LIST ---
        listModel = new DefaultListModel<>();
        refreshList();

        snippetList = new JList<>(listModel);
        snippetList.setCellRenderer(new SnippetListRenderer());
        snippetList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        snippetList.setBackground(ThemeManager.GH_WHITE);

        JScrollPane listScroll = new JScrollPane(snippetList);
        listScroll.setMinimumSize(new Dimension(200, 0));
        listScroll.setBorder(null);

        // --- MAIN CODE DISPLAY ---
        codeDisplayArea = new JTextPane();
        codeDisplayArea.setFont(ThemeManager.CODE_FONT);
        codeDisplayArea.setBackground(ThemeManager.GH_BG_LIGHT);
        codeDisplayArea.setEditable(false);
        codeDisplayArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane codeScroll = new JScrollPane(codeDisplayArea);
        codeScroll.setBorder(null);

        // --- BOTTOM ACTION BUTTONS ---
        // Added Unicode Icons
        JButton copyBtn = new JButton("\uD83D\uDCCB Copy Code");
        ThemeManager.stylePrimaryButton(copyBtn);

        JButton exportBtn = new JButton("\uD83D\uDCE4 Export to File");
        ThemeManager.styleSecondaryButton(exportBtn);

        JButton deleteBtn = new JButton("\uD83D\uDDD1 Delete Snippet");
        ThemeManager.styleDangerButton(deleteBtn);

        copyBtn.setEnabled(false);
        exportBtn.setEnabled(false);
        deleteBtn.setEnabled(false);

        JPanel codeBottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        codeBottomPanel.setBackground(ThemeManager.GH_WHITE);
        codeBottomPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, ThemeManager.GH_BORDER));

        codeBottomPanel.add(deleteBtn);
        codeBottomPanel.add(exportBtn);
        codeBottomPanel.add(copyBtn);

        // --- EVENT LISTENERS ---
        snippetList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Snippet selected = snippetList.getSelectedValue();
                if (selected != null) {
                    ((CodeHighlighter) codeHighlighter).highlight(codeDisplayArea, selected.getCodeContent(), selected.getLanguage());

                    copyBtn.setEnabled(true);
                    exportBtn.setEnabled(true);
                    deleteBtn.setEnabled(true);
                } else {
                    codeDisplayArea.setText("");
                    copyBtn.setEnabled(false);
                    exportBtn.setEnabled(false);
                    deleteBtn.setEnabled(false);
                }
            }
        });

        // Copy functionality
        copyBtn.addActionListener(e -> {
            StringSelection stringSelection = new StringSelection(codeDisplayArea.getText());
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(stringSelection, null);
            JOptionPane.showMessageDialog(this, "Code copied to clipboard!", "Copied", JOptionPane.INFORMATION_MESSAGE);
        });

        // Delete functionality
        deleteBtn.addActionListener(e -> {
            Snippet selected = snippetList.getSelectedValue();
            if (selected != null) {
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to delete '" + selected.getTitle() + "'?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

                if (confirm == JOptionPane.YES_OPTION) {
                    manager.deleteSnippet(selected);
                    refreshList();
                }
            }
        });

        // Export functionality
        exportBtn.addActionListener(e -> {
            Snippet selected = snippetList.getSelectedValue();
            if (selected != null) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setSelectedFile(new File(selected.getTitle().replaceAll(" ", "_") + ".txt"));
                if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                    try {
                        Exporter.exportToFile(selected, fileChooser.getSelectedFile().getAbsolutePath());
                        JOptionPane.showMessageDialog(this, "Exported successfully!");
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(this, "Export failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        // --- SPLIT PANE & CONTENT BOX ---
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(ThemeManager.GH_WHITE);
        rightPanel.add(codeScroll, BorderLayout.CENTER);
        rightPanel.add(codeBottomPanel, BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, listScroll, rightPanel);
        splitPane.setDividerLocation(250);
        splitPane.setBorder(null);
        splitPane.setContinuousLayout(true);
        splitPane.setBackground(ThemeManager.GH_BORDER);

        JPanel contentBox = new JPanel(new BorderLayout());
        contentBox.setBackground(ThemeManager.GH_WHITE);
        contentBox.setBorder(BorderFactory.createLineBorder(ThemeManager.GH_BORDER));
        contentBox.add(splitPane, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(contentBox, BorderLayout.CENTER);
    }

    public void refreshList() {
        listModel.clear();
        for (Snippet s : manager.getAllSnippets()) {
            listModel.addElement(s);
        }
    }
}