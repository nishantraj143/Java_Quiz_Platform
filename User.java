import java.io.Serializable;
import java.util.UUID;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String name, email, passwordHash, referralCode;
    private int coins, totalScore, quizzesPlayed;
    private boolean referralBonusUsed;

    public User(String name, String email, String passwordHash) {
        this.name = name; this.email = email; this.passwordHash = passwordHash;
        this.referralCode = "NQ" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        this.coins = 1000;
    }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public String getReferralCode() { return referralCode; }
    public int getCoins() { return coins; }
    public int getTotalScore() { return totalScore; }
    public int getQuizzesPlayed() { return quizzesPlayed; }
    public boolean isReferralBonusUsed() { return referralBonusUsed; }
    public void addCoins(int amount) { coins = Math.max(0, coins + amount); }
    public void completeQuiz(int score, int earned, int deducted) {
        totalScore += score; quizzesPlayed++; coins = Math.max(0, coins + earned - deducted);
    }
    public void applyReferralBonus() { if (!referralBonusUsed) { coins += 500; referralBonusUsed = true; } }
}
