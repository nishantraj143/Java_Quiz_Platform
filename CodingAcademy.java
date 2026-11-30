import javax.swing.*;
import java.awt.*;

public class CodingAcademy extends JFrame {
    private final User user;
    public CodingAcademy(User user) {
        this.user = user; Theme.style(this, "Coding Academy", 850, 650); setLayout(new BorderLayout(12, 12));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JLabel title = Theme.heading("CODING ACADEMY"); title.setBorder(BorderFactory.createEmptyBorder(20, 25, 0, 25)); add(title, BorderLayout.NORTH);
        String[] topics = {"Java Basics", "Control Statements", "Arrays & Strings", "OOPs", "Exception Handling", "Collections & Multithreading"};
        JList<String> list = new JList<>(topics); list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); list.setSelectedIndex(0);
        list.setFont(new Font("Arial", Font.BOLD, 17)); list.setBackground(Theme.PANEL); list.setForeground(Theme.WHITE);
        JTextArea lesson = new JTextArea(); lesson.setEditable(false); lesson.setFont(new Font("Monospaced", Font.PLAIN, 15)); lesson.setBackground(Theme.PANEL); lesson.setForeground(Theme.WHITE); lesson.setText(lessonText(topics[0]));
        list.addListSelectionListener(e -> { if (!e.getValueIsAdjusting() && list.getSelectedValue() != null) lesson.setText(lessonText(list.getSelectedValue())); });
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(list), new JScrollPane(lesson)); split.setDividerLocation(240); add(split, BorderLayout.CENTER);
        JButton practice = Theme.button("PRACTICE CHECK"); practice.addActionListener(e -> { String answer = JOptionPane.showInputDialog(this, "What is the keyword used to create an object in Java?", "Practice Problem", JOptionPane.QUESTION_MESSAGE); if (answer == null) return; if (answer.trim().equals("new")) { user.addCoins(5); UserStore.update(user); JOptionPane.showMessageDialog(this, "Correct! +5 coins. Balance: " + user.getCoins()); } else JOptionPane.showMessageDialog(this, "Try again. Hint: it is a 3-letter keyword."); });
        JPanel bottom = new JPanel(); bottom.setOpaque(false); bottom.add(practice); add(bottom, BorderLayout.SOUTH); setVisible(true);
    }
    private String lessonText(String topic) {
        switch (topic) {
            case "Java Basics": return "JAVA BASICS\n\nJava is an object-oriented, class-based language.\n\nExample:\npublic class Main {\n    public static void main(String[] args) {\n        System.out.println(\"Hello Java\");\n    }\n}\n\nOutput:\nHello Java\n\nTry changing the printed message.";
            case "Control Statements": return "CONTROL STATEMENTS\n\nif/else: makes decisions.\nfor/while: repeats statements.\nswitch: selects a matching case.\n\nExample:\nfor (int i = 1; i <= 5; i++) {\n    System.out.println(i);\n}\n\nOutput: 1 2 3 4 5";
            case "Arrays & Strings": return "ARRAYS & STRINGS\n\nAn array stores multiple values of one type.\nString represents text and is immutable.\n\nint[] nums = {10, 20, 30};\nSystem.out.println(nums[0]);\n\nOutput: 10";
            case "OOPs": return "OBJECT-ORIENTED PROGRAMMING\n\nFour key ideas:\n1. Encapsulation\n2. Inheritance\n3. Polymorphism\n4. Abstraction\n\nA class is a blueprint; an object is its instance.";
            case "Exception Handling": return "EXCEPTION HANDLING\n\nUse try, catch and finally to handle errors.\n\ntry {\n    int x = 10 / 0;\n} catch (ArithmeticException e) {\n    System.out.println(\"Cannot divide by zero\");\n}";
            default: return "COLLECTIONS & MULTITHREADING\n\nList: ordered collection, allows duplicates.\nSet: unique elements.\nMap: key-value pairs.\n\nThread.start() schedules a thread to run.\nsynchronized protects critical sections.";
        }
    }
}
