import javax.swing.*;
import java.awt.*;

public class login extends JFrame {
    private final JTextField name = new JTextField();
    private final JTextField email = new JTextField();
    private final JPasswordField password = new JPasswordField();
    private final JLabel nameLabel = Theme.label("Full name");
    private boolean registerMode = true;

    public login() {
        Theme.style(this, "Java Quiz Platform - Login", 760, 560);
        JPanel root = new JPanel(new BorderLayout(25, 20));
        root.setBackground(Theme.NAVY); root.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));
        root.add(Theme.heading("JAVA QUIZ PLATFORM"), BorderLayout.NORTH);
        JPanel form = Theme.panel(); form.setLayout(new GridLayout(0, 1, 8, 8));
        JLabel sub = Theme.label("Smart Learning • Coding Practice • Rewards");
        form.add(sub); form.add(nameLabel); styleField(name); form.add(name);
        form.add(Theme.label("Email")); styleField(email); form.add(email);
        form.add(Theme.label("Password (minimum 6 characters)")); styleField(password); form.add(password);
        JPanel actions = new JPanel(new GridLayout(1, 2, 12, 0)); actions.setOpaque(false);
        JButton submit = Theme.button("REGISTER"); JButton switchMode = Theme.button("I HAVE AN ACCOUNT");
        actions.add(submit); actions.add(switchMode); form.add(actions);
        JLabel note = Theme.label("New accounts receive 1,000 welcome coins."); form.add(note);
        root.add(form, BorderLayout.CENTER); add(root);
        submit.addActionListener(e -> submit());
        switchMode.addActionListener(e -> { registerMode = !registerMode; updateMode(submit, switchMode); });
        getRootPane().setDefaultButton(submit);
        setVisible(true);
    }
    private void styleField(JTextField f) { f.setFont(new Font("Arial", Font.PLAIN, 17)); f.setBackground(Theme.NAVY); f.setForeground(Theme.WHITE); f.setCaretColor(Theme.CYAN); f.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Theme.CYAN), BorderFactory.createEmptyBorder(8, 8, 8, 8))); }
    private void updateMode(JButton submit, JButton toggle) {
        name.setVisible(registerMode); nameLabel.setVisible(registerMode);
        submit.setText(registerMode ? "REGISTER" : "LOGIN"); toggle.setText(registerMode ? "I HAVE AN ACCOUNT" : "CREATE ACCOUNT");
        revalidate(); repaint();
    }
    private void submit() {
        try {
            User user;
            if (registerMode) user = UserStore.register(name.getText(), email.getText(), new String(password.getPassword()));
            else user = UserStore.login(email.getText(), new String(password.getPassword()));
            if (user == null) { JOptionPane.showMessageDialog(this, "Invalid email or password.", "Login failed", JOptionPane.ERROR_MESSAGE); return; }
            dispose(); new Dashboard(user, new FocusTracker());
        } catch (IllegalArgumentException ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Please check details", JOptionPane.WARNING_MESSAGE); }
    }
    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new login());
}
}
