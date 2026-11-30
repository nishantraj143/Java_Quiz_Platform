import javax.swing.*;
import java.awt.*;

public class Referral extends JFrame {
    public Referral(User user, Runnable refresh) {
        Theme.style(this, "Refer & Earn", 600, 400); setLayout(new BorderLayout(15, 15));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel content = Theme.panel(); content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.add(Theme.heading("REFER & EARN")); content.add(Box.createVerticalStrut(20));
        content.add(Theme.label("Your personal referral code:"));
        JLabel code = Theme.heading(user.getReferralCode()); code.setFont(new Font("Arial", Font.BOLD, 27)); content.add(code);
        content.add(Box.createVerticalStrut(15)); content.add(Theme.label("Share this code with a friend."));
        content.add(Theme.label("Referral reward: 500 coins (one-time demo reward)."));
        JButton copy = Theme.button("COPY CODE"); copy.addActionListener(e -> { Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new java.awt.datatransfer.StringSelection(user.getReferralCode()), null); JOptionPane.showMessageDialog(this, "Referral code copied."); });
        JButton claim = Theme.button("SIMULATE SUCCESSFUL REFERRAL (+500)");
        claim.setEnabled(!user.isReferralBonusUsed()); claim.addActionListener(e -> { user.applyReferralBonus(); UserStore.update(user); claim.setEnabled(false); refresh.run(); JOptionPane.showMessageDialog(this, "500 referral coins added!"); });
        content.add(copy); content.add(Box.createVerticalStrut(10)); content.add(claim); add(content, BorderLayout.CENTER); setVisible(true);
    }
}
