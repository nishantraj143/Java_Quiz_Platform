import java.awt.*;
import javax.swing.*;

public final class Theme {
    private Theme() {}
    public static final Color NAVY = new Color(12, 22, 43);
    public static final Color CYAN = new Color(0, 220, 255);
    public static final Color PANEL = new Color(27, 42, 66);
    public static final Color WHITE = Color.WHITE;
    public static final Color MUTED = new Color(190, 210, 230);
    public static final Color GREEN = new Color(65, 190, 130);
    public static final Color RED = new Color(230, 85, 95);

    public static void style(JFrame frame, String title, int width, int height) {
        frame.setTitle(title);
        frame.setSize(width, height);
        frame.setMinimumSize(new Dimension(760, 560));
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(NAVY);
    }
    public static JLabel heading(String value) {
        JLabel l = new JLabel(value);
        l.setForeground(CYAN);
        l.setFont(new Font("Arial", Font.BOLD, 30));
        return l;
    }
    public static JButton button(String value) {
        JButton b = new JButton(value);
        b.setFont(new Font("Arial", Font.BOLD, 15));
        b.setBackground(CYAN);
        b.setForeground(NAVY);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        return b;
    }
    public static JPanel panel() {
        JPanel p = new JPanel();
        p.setBackground(PANEL);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(CYAN, 1),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        return p;
    }
    public static JLabel label(String value) {
        JLabel l = new JLabel(value);
        l.setForeground(WHITE);
        l.setFont(new Font("Arial", Font.PLAIN, 16));
        return l;
    }
}
