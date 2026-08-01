package com.oasisinfobyte.numberguess;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

/**
 * Central place for the app's color palette, fonts, and small reusable
 * Swing components so every screen shares one consistent, branded look.
 */
public final class UITheme {

    // ---- Brand palette -------------------------------------------------
    public static final Color NAVY_DARK   = new Color(13, 20, 38);
    public static final Color NAVY_MID    = new Color(21, 32, 58);
    public static final Color NAVY_LIGHT  = new Color(32, 46, 78);
    public static final Color GOLD        = new Color(242, 168, 46);
    public static final Color GOLD_DARK   = new Color(198, 133, 22);
    public static final Color TEAL        = new Color(56, 189, 178);
    public static final Color TEXT_LIGHT  = new Color(235, 240, 250);
    public static final Color TEXT_MUTED  = new Color(150, 163, 190);
    public static final Color SUCCESS     = new Color(88, 199, 118);
    public static final Color DANGER      = new Color(224, 90, 90);
    public static final Color CARD_BG     = new Color(24, 35, 60);

    public static final Font FONT_BRAND      = new Font("SansSerif", Font.BOLD, 30);
    public static final Font FONT_TITLE      = new Font("SansSerif", Font.BOLD, 22);
    public static final Font FONT_SUBTITLE   = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font FONT_BODY       = new Font("SansSerif", Font.PLAIN, 15);
    public static final Font FONT_BODY_BOLD  = new Font("SansSerif", Font.BOLD, 15);
    public static final Font FONT_BUTTON     = new Font("SansSerif", Font.BOLD, 15);
    public static final Font FONT_MONO_BIG   = new Font("Monospaced", Font.BOLD, 42);

    private UITheme() {}

    /** A panel painted with a smooth diagonal navy gradient, used as the app background. */
    public static class GradientPanel extends JPanel {
        private final Color top;
        private final Color bottom;

        public GradientPanel(Color top, Color bottom) {
            this.top = top;
            this.bottom = bottom;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint gp = new GradientPaint(0, 0, top, getWidth(), getHeight(), bottom);
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    /** A card-style panel with rounded corners and a subtle border, floated over the gradient background. */
    public static class RoundedCard extends JPanel {
        private final int arc;

        public RoundedCard(int arc) {
            this.arc = arc;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(CARD_BG);
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, arc, arc));
            g2.setColor(NAVY_LIGHT);
            g2.setStroke(new BasicStroke(1.4f));
            g2.draw(new RoundRectangle2D.Float(0.5f, 0.5f, getWidth() - 2, getHeight() - 2, arc, arc));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** A flat, rounded, hover-aware button used for all primary/secondary actions. */
    public static class RoundedButton extends JButton {
        private Color base;
        private final Color hover;
        private final Color textColor;

        public RoundedButton(String text, Color base, Color hover, Color textColor) {
            super(text);
            this.base = base;
            this.hover = hover;
            this.textColor = textColor;
            setFont(FONT_BUTTON);
            setForeground(textColor);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorder(new EmptyBorder(12, 22, 12, 22));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { setBackgroundColor(hover); }
                @Override public void mouseExited(MouseEvent e) { setBackgroundColor(base); }
            });
        }

        private Color currentColor;
        { currentColor = null; }

        private void setBackgroundColor(Color c) {
            this.currentColor = c;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color fill = currentColor != null ? currentColor : base;
            if (!isEnabled()) fill = NAVY_LIGHT;
            g2.setColor(fill);
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 14, 14));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** A rounded, dark-themed text field consistent with the brand look. */
    public static class RoundedTextField extends JTextField {
        public RoundedTextField(int columns) {
            super(columns);
            setOpaque(false);
            setForeground(TEXT_LIGHT);
            setCaretColor(GOLD);
            setFont(FONT_BODY);
            setBorder(new EmptyBorder(10, 14, 10, 14));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(NAVY_LIGHT);
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
