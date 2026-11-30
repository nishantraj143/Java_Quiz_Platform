import javax.swing.*;
import java.awt.*;

public class Score extends JFrame {
    public Score(User user, String topic, int total, int correct, int wrong, int score,
                 int earned, int deducted, int switches, Runnable refresh) {
        Theme.style(this, "Java Quiz Platform - Result", 720, 570);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel root = new JPanel(new BorderLayout(15, 15)); root.setBackground(Theme.NAVY); root.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
        JLabel title = Theme.heading("QUIZ COMPLETED!"); title.setHorizontalAlignment(SwingConstants.CENTER); root.add(title, BorderLayout.NORTH);
        JPanel details = Theme.panel(); details.setLayout(new GridLayout(0, 2, 12, 12));
        addRow(details, "Student", user.getName()); addRow(details, "Topic", topic); addRow(details, "Total questions", String.valueOf(total));
        addRow(details, "Correct answers", String.valueOf(correct)); addRow(details, "Wrong / unanswered", String.valueOf(wrong));
        addRow(details, "Score", score + " / " + (total * 10)); addRow(details, "Coins earned", "+" + earned); addRow(details, "Coins deducted", "-" + deducted);
        addRow(details, "Total coin balance", String.valueOf(user.getCoins())); addRow(details, "Focus switches", switches + " times");
        root.add(details, BorderLayout.CENTER);
        JPanel actions = new JPanel(); actions.setOpaque(false); JButton home = Theme.button("BACK TO HOME"); JButton exit = Theme.button("EXIT");
        home.addActionListener(e -> { dispose(); refresh.run(); });
        exit.addActionListener(e -> { dispose(); System.exit(0); }); actions.add(home); actions.add(exit); root.add(actions, BorderLayout.SOUTH);
        add(root); setVisible(true);
    }
    private void addRow(JPanel p, String key, String value) { p.add(Theme.label(key)); JLabel v = Theme.label(value); v.setForeground(Theme.CYAN); p.add(v); }
}
