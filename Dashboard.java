import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame {
    private final User user;
    private final FocusTracker tracker;
    private JLabel coinsLabel;
    public Dashboard(User user, FocusTracker tracker) {
        this.user = user; this.tracker = tracker;
        Theme.style(this, "Java Quiz Platform - Dashboard", 950, 650);
        setLayout(new BorderLayout(20, 20));
        JPanel top = new JPanel(new BorderLayout()); top.setOpaque(false); top.setBorder(BorderFactory.createEmptyBorder(25, 30, 0, 30));
        top.add(Theme.heading("HOME DASHBOARD"), BorderLayout.WEST);
        coinsLabel = Theme.label("Coins: " + user.getCoins()); coinsLabel.setFont(new Font("Arial", Font.BOLD, 20)); top.add(coinsLabel, BorderLayout.EAST); add(top, BorderLayout.NORTH);
        JPanel center = new JPanel(new GridLayout(2, 2, 18, 18)); center.setOpaque(false); center.setBorder(BorderFactory.createEmptyBorder(15, 30, 25, 30));
        center.add(tile("QUIZ", "Topic-wise quizzes and rewards", e -> new Quiz(user, tracker, this::refresh)));
        center.add(tile("CODING ACADEMY", "Learn Java and solve practice tasks", e -> new CodingAcademy(user)));
        center.add(tile("REFER & EARN", "Share your referral code", e -> new Referral(user, this::refresh)));
        center.add(tile("PROFILE & FOCUS REPORT", "View progress and focus events", e -> new Profile(user, tracker)));
        add(center, BorderLayout.CENTER);
        addWindowFocusListener(new WindowAdapter() { public void windowLostFocus(WindowEvent e) { tracker.recordSwitch(); } });
        setVisible(true);
    }
    private JPanel tile(String title, String description, ActionListener action) {
        JPanel p = Theme.panel(); p.setLayout(new BorderLayout(10, 12));
        JLabel h = Theme.heading(title); h.setFont(new Font("Arial", Font.BOLD, 21)); p.add(h, BorderLayout.NORTH);
        p.add(Theme.label("<html>" + description + "</html>"), BorderLayout.CENTER);
        JButton b = Theme.button("OPEN"); b.addActionListener(action); p.add(b, BorderLayout.SOUTH); return p;
    }
    private void refresh() { coinsLabel.setText("Coins: " + user.getCoins()); }
}
