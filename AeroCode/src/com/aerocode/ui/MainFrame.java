package com.aerocode.ui;

import com.aerocode.service.SnippetManager;
import com.aerocode.util.ThemeManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {
    private SnippetManager manager;
    private JPanel cardPanel;
    private CardLayout cardLayout;

    private JButton searchNavBtn;
    private JButton addNavBtn;

    public MainFrame() {
        manager = new SnippetManager();

        setTitle("AeroCode Workspace");
        setSize(1050, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(ThemeManager.GH_BG_LIGHT);

        // --- 1. DARK GITHUB HEADER ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(36, 41, 47));
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel logoLabel = new JLabel(" AeroCode");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logoLabel.setForeground(Color.WHITE);
        headerPanel.add(logoLabel, BorderLayout.WEST);

        // --- 2. GITHUB-STYLE REPO NAVIGATION BAR ---
        JPanel navBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        navBar.setBackground(ThemeManager.GH_BG_LIGHT);
        navBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.GH_BORDER),
                new EmptyBorder(10, 20, 0, 20)
        ));

        searchNavBtn = createNavButton("Search Snippets", true);
        addNavBtn = createNavButton("Add New Snippet", false);

        searchNavBtn.addActionListener(e -> switchTab("SEARCH", searchNavBtn, addNavBtn));
        addNavBtn.addActionListener(e -> switchTab("ADD", addNavBtn, searchNavBtn));

        navBar.add(searchNavBtn);
        navBar.add(addNavBtn);

        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(headerPanel, BorderLayout.NORTH);
        topContainer.add(navBar, BorderLayout.SOUTH);

        // --- 3. MAIN CONTENT AREA (Card Layout) ---
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBackground(ThemeManager.GH_BG_LIGHT);
        cardPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        SearchPanel searchPanel = new SearchPanel(manager);
        AddSnippetPanel addPanel = new AddSnippetPanel(manager, searchPanel);

        cardPanel.add(searchPanel, "SEARCH");
        cardPanel.add(addPanel, "ADD");

        // --- 4. IDE STATUS BAR ---
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, ThemeManager.GH_BORDER),
                new EmptyBorder(4, 15, 4, 15)
        ));
        statusBar.setBackground(ThemeManager.GH_BG_LIGHT);

        JLabel statusText = new JLabel("\u2713 System Ready");
        statusText.setFont(ThemeManager.SMALL_FONT);
        statusText.setForeground(ThemeManager.GH_TEXT_MUTED);

        JLabel metricsText = new JLabel("AeroCode v1.0  |  UTF-8  |  Local Vault Active \uD83D\uDD12");
        metricsText.setFont(ThemeManager.SMALL_FONT);
        metricsText.setForeground(ThemeManager.GH_TEXT_MUTED);

        statusBar.add(statusText, BorderLayout.WEST);
        statusBar.add(metricsText, BorderLayout.EAST);

        // --- ASSEMBLE WINDOW ---
        setLayout(new BorderLayout());
        add(topContainer, BorderLayout.NORTH);
        add(cardPanel, BorderLayout.CENTER);
        add(statusBar, BorderLayout.SOUTH);
    }

    private JButton createNavButton(String text, boolean isActive) {
        JButton btn = new JButton(text);
        btn.setFont(ThemeManager.MAIN_FONT);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        setNavButtonActive(btn, isActive);
        return btn;
    }

    private void setNavButtonActive(JButton btn, boolean isActive) {
        if (isActive) {
            btn.setForeground(ThemeManager.GH_TEXT_MAIN);
            btn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(253, 140, 115)),
                    new EmptyBorder(8, 5, 8, 5)
            ));
        } else {
            btn.setForeground(ThemeManager.GH_TEXT_MUTED);
            btn.setBorder(new EmptyBorder(8, 5, 11, 5));
        }
    }

    private void switchTab(String cardName, JButton activeBtn, JButton inactiveBtn) {
        cardLayout.show(cardPanel, cardName);
        setNavButtonActive(activeBtn, true);
        setNavButtonActive(inactiveBtn, false);
    }
}