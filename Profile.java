import javax.swing.*;
import java.awt.*;

public class Profile extends JFrame {
    public Profile(User user, FocusTracker tracker) {
        Theme.style(this, "Profile & Focus Tracking", 700, 520); setLayout(new BorderLayout(15, 15));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel content = Theme.panel(); content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.add(Theme.heading("PROFILE & FOCUS REPORT")); content.add(Box.createVerticalStrut(15));
        content.add(Theme.label("Name: " + user.getName())); content.add(Theme.label("Email: " + user.getEmail()));
        content.add(Theme.label("Coin balance: " + user.getCoins())); content.add(Theme.label("Quizzes completed: " + user.getQuizzesPlayed()));
        content.add(Theme.label("Total quiz score: " + user.getTotalScore())); content.add(Theme.label("Focus switches in this session: " + tracker.getSwitches()));
        content.add(Box.createVerticalStrut(10)); content.add(Theme.label("Recent focus events (window lost focus):"));
        JTextArea events = new JTextArea(); events.setEditable(false); events.setBackground(Theme.NAVY); events.setForeground(Theme.MUTED);
        if (tracker.getEvents().isEmpty()) events.setText("No focus switches recorded in this session.");
        else for (String event : tracker.getEvents()) events.append(event + "\n");
        JScrollPane scroll = new JScrollPane(events); scroll.setPreferredSize(new Dimension(580, 150)); content.add(scroll);
        content.add(Theme.label("Note: This demo records window focus changes only; it does not read other apps or websites."));
        add(content, BorderLayout.CENTER); setVisible(true);
    }
}
