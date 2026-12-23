package ui;

import javax.swing.*;
import java.awt.*;

/**
 * Shared visual theme matching Login, Signup, Dashboard, ManageTransactions, and ViewReports.
 */
public final class UITheme {

    public static final Color NAVY = new Color(24, 49, 83);
    public static final Color BLUE = new Color(36, 99, 166);
    public static final Color DANGER = new Color(190, 55, 55);
    public static final Color BG = new Color(241, 244, 249);
    public static final Color BORDER = new Color(210, 218, 230);

    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 23);
    public static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font INPUT_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 13);

    private UITheme() {}

    public static JPanel createHeader(String titleText, String subtitleText) {
        JPanel header = new JPanel(new BorderLayout(0, 4));
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));

        JLabel title = new JLabel(titleText);
        title.setFont(HEADER_FONT);
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.NORTH);

        if (subtitleText != null && !subtitleText.isEmpty()) {
            JLabel subtitle = new JLabel(subtitleText);
            subtitle.setFont(SUBTITLE_FONT);
            subtitle.setForeground(new Color(210, 222, 240));
            header.add(subtitle, BorderLayout.SOUTH);
        }
        return header;
    }

    public static JPanel createCardPanel() {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(28, 36, 28, 36)
        ));
        return card;
    }

    public static JPanel wrapInPage(JPanel card) {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(BG);
        wrapper.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
        wrapper.add(card);
        return wrapper;
    }

    public static JLabel styledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        label.setForeground(NAVY);
        return label;
    }

    public static void styleInput(JComponent field) {
        field.setFont(INPUT_FONT);
        if (field instanceof JTextField || field instanceof JComboBox) {
            field.setPreferredSize(new Dimension(260, 36));
        }
    }

    public static void styleButton(JButton button, Color bg) {
        button.setBackground(bg);
        button.setForeground(Color.WHITE);
        button.setFont(BUTTON_FONT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
    }

    public static void stylePrimaryButton(JButton button) {
        styleButton(button, BLUE);
    }

    public static void styleSecondaryButton(JButton button) {
        styleButton(button, NAVY);
    }

    public static void styleDangerButton(JButton button) {
        styleButton(button, DANGER);
    }
}
