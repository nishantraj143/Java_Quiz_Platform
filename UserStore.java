import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public final class UserStore {
    private static final Path FILE = Paths.get("data", "users.ser");
    private static Map<String, User> users = load();
    private UserStore() {}

    @SuppressWarnings("unchecked")
    private static Map<String, User> load() {
        try {
            if (Files.exists(FILE)) {
                try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(FILE))) {
                    return (Map<String, User>) in.readObject();
                }
            }
        } catch (Exception ex) { System.err.println("Could not load saved users: " + ex.getMessage()); }
        return new HashMap<>();
    }
    private static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(FILE))) { out.writeObject(users); }
        } catch (IOException ex) { throw new IllegalStateException("Could not save user data", ex); }
    }
    public static synchronized User register(String name, String email, String password) {
        String key = email.trim().toLowerCase(Locale.ROOT);
        if (users.containsKey(key)) throw new IllegalArgumentException("An account with this email already exists.");
        if (name.trim().isEmpty() || key.isEmpty() || password.length() < 6)
            throw new IllegalArgumentException("Enter name, email and a password of at least 6 characters.");
        User user = new User(name.trim(), key, hash(password));
        users.put(key, user); save(); return user;
    }
    public static synchronized User login(String email, String password) {
        User user = users.get(email.trim().toLowerCase(Locale.ROOT));
        if (user == null || !user.getPasswordHash().equals(hash(password))) return null;
        return user;
    }
    public static synchronized void update(User user) { users.put(user.getEmail(), user); save(); }
    public static synchronized boolean referralCodeExists(String code) {
        return users.values().stream().anyMatch(u -> u.getReferralCode().equalsIgnoreCase(code.trim()));
    }
    private static String hash(String value) {
        try {
            byte[] bytes = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder result = new StringBuilder();
            for (byte b : bytes) result.append(String.format("%02x", b));
            return result.toString();
        } catch (NoSuchAlgorithmException ex) { throw new IllegalStateException(ex); }
    }
}
