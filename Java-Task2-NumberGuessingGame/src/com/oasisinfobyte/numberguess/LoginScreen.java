package com.oasisinfobyte.numberguess;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Branded landing/login screen shown when the app launches.
 * Collects the player's name, then hands off to the main game window.
 */
public class LoginScreen extends JFrame {

    public LoginScreen() {
        setTitle("Oasis Infobyte \u2014 Number Guessing Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960, 620);
        setMinimumSize(new Dimension(820, 560));
        setLocationRelativeTo(null);

        UITheme.GradientPanel background = new UITheme.GradientPanel(UITheme.NAVY_DARK, new Color(9, 14, 28));
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        // ---- Brand header (top) ----
        JPanel brandPanel = new JPanel();
        brandPanel.setOpaque(false);
        brandPanel.setLayout(new BoxLayout(brandPanel, BoxLayout.Y_AXIS));

        JLabel companyLabel = new JLabel("OASIS INFOBYTE");
        companyLabel.setFont(UITheme.FONT_BRAND);
        companyLabel.setForeground(UITheme.GOLD);
        companyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel taglineLabel = new JLabel("Summer Internship Program \u2013 Java Development Track");
        taglineLabel.setFont(UITheme.FONT_SUBTITLE);
        taglineLabel.setForeground(UITheme.TEXT_MUTED);
        taglineLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        brandPanel.add(companyLabel);
        brandPanel.add(Box.createVerticalStrut(6));
        brandPanel.add(taglineLabel);

        // ---- Login card (center) ----
        UITheme.RoundedCard card = new UITheme.RoundedCard(22);
        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(430, 340));
        card.setBorder(new EmptyBorder(36, 36, 36, 36));

        GridBagConstraints cc = new GridBagConstraints();
        cc.gridx = 0;
        cc.fill = GridBagConstraints.HORIZONTAL;
        cc.insets = new Insets(6, 0, 6, 0);

        JLabel gameTitle = new JLabel("NUMBER GUESSING GAME");
        gameTitle.setFont(UITheme.FONT_TITLE);
        gameTitle.setForeground(UITheme.TEXT_LIGHT);
        gameTitle.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel iconLabel = new JLabel("\uD83C\uDFAF", SwingConstants.CENTER);
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 46));

        JLabel promptLabel = new JLabel("Enter your name to begin");
        promptLabel.setFont(UITheme.FONT_BODY);
        promptLabel.setForeground(UITheme.TEXT_MUTED);
        promptLabel.setHorizontalAlignment(SwingConstants.CENTER);

        UITheme.RoundedTextField nameField = new UITheme.RoundedTextField(18);
        nameField.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel errorLabel = new JLabel(" ");
        errorLabel.setFont(UITheme.FONT_SUBTITLE);
        errorLabel.setForeground(UITheme.DANGER);
        errorLabel.setHorizontalAlignment(SwingConstants.CENTER);

        UITheme.RoundedButton startButton = new UITheme.RoundedButton(
                "START GAME", UITheme.GOLD, UITheme.GOLD_DARK, UITheme.NAVY_DARK);
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        Runnable attemptLogin = () -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                errorLabel.setText("Please enter your name to continue");
                return;
            }
            dispose();
            SwingUtilities.invokeLater(() -> new GameFrame(name).setVisible(true));
        };

        startButton.addActionListener(e -> attemptLogin.run());
        nameField.addActionListener(e -> attemptLogin.run());

        card.add(iconLabel, cc);
        card.add(gameTitle, cc);
        cc.insets = new Insets(2, 0, 16, 0);
        card.add(promptLabel, cc);
        cc.insets = new Insets(6, 0, 6, 0);
        card.add(nameField, cc);
        card.add(errorLabel, cc);
        cc.insets = new Insets(14, 0, 0, 0);
        card.add(startButton, cc);

        // ---- Footer ----
        JLabel footerLabel = new JLabel("OIBSIP  \u2022  Task 2: Number Guessing Game  \u2022  Built in Java Swing");
        footerLabel.setFont(UITheme.FONT_SUBTITLE);
        footerLabel.setForeground(UITheme.TEXT_MUTED);
        footerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // ---- Assemble with GridBagLayout so everything centers nicely ----
        GridBagConstraints outer = new GridBagConstraints();
        outer.gridx = 0;
        outer.weightx = 1;
        outer.anchor = GridBagConstraints.CENTER;

        outer.gridy = 0;
        outer.insets = new Insets(50, 0, 30, 0);
        background.add(brandPanel, outer);

        outer.gridy = 1;
        outer.insets = new Insets(0, 0, 0, 0);
        outer.weighty = 1;
        outer.anchor = GridBagConstraints.CENTER;
        background.add(card, outer);

        outer.gridy = 2;
        outer.weighty = 0;
        outer.insets = new Insets(20, 0, 24, 0);
        outer.anchor = GridBagConstraints.SOUTH;
        background.add(footerLabel, outer);
    }
}
