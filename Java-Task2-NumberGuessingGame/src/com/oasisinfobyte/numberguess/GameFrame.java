package com.oasisinfobyte.numberguess;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Main application window. Uses a CardLayout to move the player between
 * the difficulty-selection screen and the active gameplay screen, while
 * a persistent sidebar tracks score history across rounds.
 */
public class GameFrame extends JFrame {

    private static final String CARD_DIFFICULTY = "difficulty";
    private static final String CARD_GAME = "game";

    private final String playerName;
    private final GameEngine engine = new GameEngine();
    private final List<RoundResult> history = new ArrayList<>();
    private int roundNumber = 0;

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cardHolder = new JPanel();

    // Game screen widgets (fields so listeners/helpers can update them)
    private JLabel targetRangeLabel;
    private JLabel difficultyBadge;
    private JLabel attemptsLabel;
    private JLabel feedbackLabel;
    private UITheme.RoundedTextField guessField;
    private UITheme.RoundedButton guessButton;
    private JProgressBar attemptsBar;
    private JPanel historyListPanel;
    private JLabel scoreSummaryLabel;

    public GameFrame(String playerName) {
        this.playerName = playerName;

        setTitle("Oasis Infobyte \u2014 Number Guessing Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1040, 680);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);

        UITheme.GradientPanel root = new UITheme.GradientPanel(UITheme.NAVY_DARK, new Color(9, 14, 28));
        root.setLayout(new BorderLayout());
        setContentPane(root);

        root.add(buildTopBar(), BorderLayout.NORTH);

        JPanel centerSplit = new JPanel(new BorderLayout(20, 0));
        centerSplit.setOpaque(false);
        centerSplit.setBorder(new EmptyBorder(10, 24, 24, 24));

        cardHolder.setOpaque(false);
        cardHolder.setLayout(cardLayout);
        cardHolder.add(buildDifficultyCard(), CARD_DIFFICULTY);
        cardHolder.add(buildGameCard(), CARD_GAME);

        centerSplit.add(cardHolder, BorderLayout.CENTER);
        centerSplit.add(buildSidebar(), BorderLayout.EAST);

        root.add(centerSplit, BorderLayout.CENTER);
    }

    // ---------------------------------------------------------------
    // Top bar
    // ---------------------------------------------------------------
    private JComponent buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);
        bar.setBorder(new EmptyBorder(20, 24, 10, 24));

        JLabel brand = new JLabel("OASIS INFOBYTE");
        brand.setFont(new Font("SansSerif", Font.BOLD, 20));
        brand.setForeground(UITheme.GOLD);

        JLabel welcome = new JLabel("Player: " + playerName);
        welcome.setFont(UITheme.FONT_BODY_BOLD);
        welcome.setForeground(UITheme.TEXT_LIGHT);

        bar.add(brand, BorderLayout.WEST);
        bar.add(welcome, BorderLayout.EAST);
        return bar;
    }

    // ---------------------------------------------------------------
    // Difficulty selection card
    // ---------------------------------------------------------------
    private JComponent buildDifficultyCard() {
        JPanel wrap = new JPanel(new GridBagLayout());
        wrap.setOpaque(false);

        UITheme.RoundedCard card = new UITheme.RoundedCard(20);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(34, 40, 34, 40));
        card.setPreferredSize(new Dimension(480, 400));

        JLabel title = new JLabel("Choose Your Difficulty");
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.TEXT_LIGHT);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Guess the secret number before you run out of attempts");
        subtitle.setFont(UITheme.FONT_SUBTITLE);
        subtitle.setForeground(UITheme.TEXT_MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(26));

        card.add(difficultyOptionRow(GameEngine.Difficulty.EASY, "1 \u2013 50", "10 attempts", UITheme.SUCCESS));
        card.add(Box.createVerticalStrut(14));
        card.add(difficultyOptionRow(GameEngine.Difficulty.MEDIUM, "1 \u2013 100", "7 attempts", UITheme.GOLD));
        card.add(Box.createVerticalStrut(14));
        card.add(difficultyOptionRow(GameEngine.Difficulty.HARD, "1 \u2013 200", "5 attempts", UITheme.DANGER));

        wrap.add(card);
        return wrap;
    }

    private JComponent difficultyOptionRow(GameEngine.Difficulty difficulty, String range, String attempts, Color accent) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(400, 70));
        row.setBorder(new EmptyBorder(0, 0, 0, 0));

        JPanel inner = new JPanel(new BorderLayout());
        inner.setBackground(UITheme.NAVY_LIGHT);
        inner.setBorder(new EmptyBorder(14, 18, 14, 18));

        JLabel nameLabel = new JLabel(difficulty.getLabel());
        nameLabel.setFont(UITheme.FONT_BODY_BOLD);
        nameLabel.setForeground(accent);

        JLabel detailLabel = new JLabel(range + "  \u00b7  " + attempts);
        detailLabel.setFont(UITheme.FONT_SUBTITLE);
        detailLabel.setForeground(UITheme.TEXT_MUTED);

        JPanel textCol = new JPanel();
        textCol.setOpaque(false);
        textCol.setLayout(new BoxLayout(textCol, BoxLayout.Y_AXIS));
        textCol.add(nameLabel);
        textCol.add(detailLabel);

        UITheme.RoundedButton playButton = new UITheme.RoundedButton("PLAY", accent, accent.darker(), UITheme.NAVY_DARK);
        playButton.addActionListener(e -> startRound(difficulty));

        inner.add(textCol, BorderLayout.WEST);
        inner.add(playButton, BorderLayout.EAST);
        row.add(inner, BorderLayout.CENTER);
        return row;
    }

    // ---------------------------------------------------------------
    // Gameplay card
    // ---------------------------------------------------------------
    private JComponent buildGameCard() {
        JPanel wrap = new JPanel(new GridBagLayout());
        wrap.setOpaque(false);

        UITheme.RoundedCard card = new UITheme.RoundedCard(20);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(30, 44, 30, 44));
        card.setPreferredSize(new Dimension(520, 460));

        difficultyBadge = new JLabel("MEDIUM");
        difficultyBadge.setFont(UITheme.FONT_SUBTITLE);
        difficultyBadge.setForeground(UITheme.GOLD);
        difficultyBadge.setAlignmentX(Component.CENTER_ALIGNMENT);

        targetRangeLabel = new JLabel("Guess a number between 1 and 100");
        targetRangeLabel.setFont(UITheme.FONT_TITLE);
        targetRangeLabel.setForeground(UITheme.TEXT_LIGHT);
        targetRangeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        attemptsLabel = new JLabel("Attempts used: 0 / 7");
        attemptsLabel.setFont(UITheme.FONT_BODY);
        attemptsLabel.setForeground(UITheme.TEXT_MUTED);
        attemptsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        attemptsBar = new JProgressBar(0, 7);
        attemptsBar.setValue(0);
        attemptsBar.setPreferredSize(new Dimension(300, 10));
        attemptsBar.setMaximumSize(new Dimension(300, 10));
        attemptsBar.setForeground(UITheme.GOLD);
        attemptsBar.setBackground(UITheme.NAVY_LIGHT);
        attemptsBar.setBorderPainted(false);
        attemptsBar.setAlignmentX(Component.CENTER_ALIGNMENT);

        feedbackLabel = new JLabel(" ");
        feedbackLabel.setFont(UITheme.FONT_MONO_BIG);
        feedbackLabel.setForeground(UITheme.TEXT_LIGHT);
        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        feedbackLabel.setHorizontalAlignment(SwingConstants.CENTER);

        guessField = new UITheme.RoundedTextField(10);
        guessField.setHorizontalAlignment(SwingConstants.CENTER);
        guessField.setMaximumSize(new Dimension(220, 46));
        guessField.setAlignmentX(Component.CENTER_ALIGNMENT);
        guessField.setFont(new Font("SansSerif", Font.BOLD, 18));

        guessButton = new UITheme.RoundedButton("SUBMIT GUESS", UITheme.GOLD, UITheme.GOLD_DARK, UITheme.NAVY_DARK);
        guessButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        guessButton.addActionListener(e -> submitGuess());
        guessField.addActionListener(e -> submitGuess());

        UITheme.RoundedButton backButton = new UITheme.RoundedButton("CHANGE DIFFICULTY", UITheme.NAVY_LIGHT, UITheme.NAVY_MID, UITheme.TEXT_LIGHT);
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.addActionListener(e -> cardLayout.show(cardHolder, CARD_DIFFICULTY));

        card.add(difficultyBadge);
        card.add(Box.createVerticalStrut(4));
        card.add(targetRangeLabel);
        card.add(Box.createVerticalStrut(16));
        card.add(attemptsBar);
        card.add(Box.createVerticalStrut(6));
        card.add(attemptsLabel);
        card.add(Box.createVerticalStrut(20));
        card.add(feedbackLabel);
        card.add(Box.createVerticalStrut(20));
        card.add(guessField);
        card.add(Box.createVerticalStrut(14));
        card.add(guessButton);
        card.add(Box.createVerticalStrut(10));
        card.add(backButton);

        wrap.add(card);
        return wrap;
    }

    // ---------------------------------------------------------------
    // Sidebar: live score history
    // ---------------------------------------------------------------
    private JComponent buildSidebar() {
        UITheme.RoundedCard sidebar = new UITheme.RoundedCard(20);
        sidebar.setLayout(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(300, 10));
        sidebar.setBorder(new EmptyBorder(24, 22, 24, 22));

        JLabel title = new JLabel("SCORE HISTORY");
        title.setFont(UITheme.FONT_BODY_BOLD);
        title.setForeground(UITheme.GOLD);

        scoreSummaryLabel = new JLabel("No rounds played yet");
        scoreSummaryLabel.setFont(UITheme.FONT_SUBTITLE);
        scoreSummaryLabel.setForeground(UITheme.TEXT_MUTED);

        JPanel headerCol = new JPanel();
        headerCol.setOpaque(false);
        headerCol.setLayout(new BoxLayout(headerCol, BoxLayout.Y_AXIS));
        headerCol.add(title);
        headerCol.add(Box.createVerticalStrut(4));
        headerCol.add(scoreSummaryLabel);
        headerCol.add(Box.createVerticalStrut(14));

        historyListPanel = new JPanel();
        historyListPanel.setOpaque(false);
        historyListPanel.setLayout(new BoxLayout(historyListPanel, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(historyListPanel);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(14);

        sidebar.add(headerCol, BorderLayout.NORTH);
        sidebar.add(scroll, BorderLayout.CENTER);
        return sidebar;
    }

    private void refreshHistoryPanel() {
        historyListPanel.removeAll();
        for (int i = history.size() - 1; i >= 0; i--) {
            RoundResult r = history.get(i);
            JLabel line = new JLabel("<html><body style='width:220px'>" + r.getSummaryLine() + "</body></html>");
            line.setFont(UITheme.FONT_SUBTITLE);
            line.setForeground(r.isWon() ? UITheme.SUCCESS : UITheme.DANGER);
            line.setBorder(new EmptyBorder(6, 0, 6, 0));
            historyListPanel.add(line);
        }
        historyListPanel.revalidate();
        historyListPanel.repaint();

        long wins = history.stream().filter(RoundResult::isWon).count();
        if (history.isEmpty()) {
            scoreSummaryLabel.setText("No rounds played yet");
        } else {
            scoreSummaryLabel.setText(wins + " won \u00b7 " + (history.size() - wins) + " lost \u00b7 " + history.size() + " total");
        }
    }

    // ---------------------------------------------------------------
    // Game flow
    // ---------------------------------------------------------------
    private void startRound(GameEngine.Difficulty difficulty) {
        roundNumber++;
        engine.startNewRound(difficulty);

        difficultyBadge.setText(difficulty.getLabel().toUpperCase() + "  \u00b7  ROUND " + roundNumber);
        difficultyBadge.setForeground(
                difficulty == GameEngine.Difficulty.EASY ? UITheme.SUCCESS :
                difficulty == GameEngine.Difficulty.HARD ? UITheme.DANGER : UITheme.GOLD);
        targetRangeLabel.setText("Guess a number between " + difficulty.getMin() + " and " + difficulty.getMax());
        attemptsBar.setMaximum(difficulty.getMaxAttempts());
        attemptsBar.setValue(0);
        attemptsLabel.setText("Attempts used: 0 / " + difficulty.getMaxAttempts());
        feedbackLabel.setText(" ");
        feedbackLabel.setForeground(UITheme.TEXT_LIGHT);
        guessField.setText("");
        guessField.setEnabled(true);
        guessButton.setEnabled(true);
        guessButton.setText("SUBMIT GUESS");
        guessButton.setBackground(UITheme.GOLD);

        cardLayout.show(cardHolder, CARD_GAME);
        SwingUtilities.invokeLater(guessField::requestFocusInWindow);
    }

    private void submitGuess() {
        String text = guessField.getText().trim();
        if (text.isEmpty()) {
            flashFeedback("Enter a number first", UITheme.DANGER);
            return;
        }
        int guess;
        try {
            guess = Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            flashFeedback("Numbers only, please", UITheme.DANGER);
            return;
        }
        GameEngine.Difficulty d = engine.getDifficulty();
        if (guess < d.getMin() || guess > d.getMax()) {
            flashFeedback("Stay within " + d.getMin() + "\u2013" + d.getMax(), UITheme.DANGER);
            return;
        }

        GameEngine.GuessResult result = engine.evaluateGuess(guess);
        attemptsBar.setValue(engine.getAttemptsUsed());
        attemptsLabel.setText("Attempts used: " + engine.getAttemptsUsed() + " / " + d.getMaxAttempts());
        guessField.setText("");

        if (result == GameEngine.GuessResult.CORRECT) {
            flashFeedback("Correct! \uD83C\uDF89", UITheme.SUCCESS);
            endRound(true);
        } else if (engine.isOutOfAttempts()) {
            flashFeedback((result == GameEngine.GuessResult.TOO_HIGH ? "Too High!" : "Too Low!")
                    + "  Out of attempts.", UITheme.DANGER);
            endRound(false);
        } else {
            String hint = result == GameEngine.GuessResult.TOO_HIGH ? "Too High!" : "Too Low!";
            flashFeedback(hint, UITheme.GOLD);
        }
    }

    private void flashFeedback(String text, Color color) {
        feedbackLabel.setText(text);
        feedbackLabel.setForeground(color);
    }

    private void endRound(boolean won) {
        history.add(new RoundResult(roundNumber, won, engine.getAttemptsUsed(), engine.getTargetNumber(), engine.getDifficulty().getLabel()));
        refreshHistoryPanel();

        guessField.setEnabled(false);
        guessButton.setText(won ? "PLAY AGAIN" : "TRY AGAIN");
        guessButton.setBackground(won ? UITheme.SUCCESS : UITheme.DANGER);

        if (!won) {
            feedbackLabel.setText("You Lost! The number was " + engine.getTargetNumber());
            feedbackLabel.setForeground(UITheme.DANGER);
        }

        // Repurpose the submit button into a "Play Again" trigger for one click.
        for (var l : guessButton.getActionListeners()) guessButton.removeActionListener(l);
        guessButton.addActionListener(e -> cardLayout.show(cardHolder, CARD_DIFFICULTY));
        guessButton.setEnabled(true);
    }
}
