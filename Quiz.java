import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class Quiz extends JFrame {
    private final User user; private final FocusTracker tracker; private final Runnable refresh;
    private List<Question> questions; private int index, score, correct, wrong, earned, deducted, seconds = 30;
    private javax.swing.Timer timer; private JLabel timerLabel, questionLabel, progressLabel, feedback;
    private JPanel answerPanel; private ButtonGroup group; private JTextField textAnswer;
    private String topic;

    public Quiz(User user, FocusTracker tracker, Runnable refresh) {
        this.user = user; this.tracker = tracker; this.refresh = refresh;
        String selected = (String) JOptionPane.showInputDialog(this, "Choose a topic folder:", "Select Topic", JOptionPane.QUESTION_MESSAGE, null, QuestionBank.TOPICS.toArray(), QuestionBank.TOPICS.get(0));
        if (selected == null) { dispose(); return; }
        topic = selected; questions = QuestionBank.forTopic(topic);
        if (questions.isEmpty()) { JOptionPane.showMessageDialog(this, "No questions available."); dispose(); return; }
        Theme.style(this, "Java Quiz - " + topic, 850, 620); setLayout(new BorderLayout(15, 15));
        JPanel top = new JPanel(new BorderLayout()); top.setOpaque(false); top.setBorder(BorderFactory.createEmptyBorder(20, 25, 0, 25));
        top.add(Theme.heading(topic), BorderLayout.WEST); timerLabel = Theme.label("Time: 30s"); timerLabel.setForeground(Theme.CYAN); top.add(timerLabel, BorderLayout.EAST); add(top, BorderLayout.NORTH);
        JPanel body = Theme.panel(); body.setLayout(new BorderLayout(15, 15));
        progressLabel = Theme.label(""); questionLabel = Theme.label(""); questionLabel.setFont(new Font("Arial", Font.BOLD, 21));
        JPanel q = new JPanel(new GridLayout(2, 1, 5, 5)); q.setOpaque(false); q.add(progressLabel); q.add(questionLabel); body.add(q, BorderLayout.NORTH);
        answerPanel = new JPanel(); answerPanel.setOpaque(false); answerPanel.setLayout(new BoxLayout(answerPanel, BoxLayout.Y_AXIS)); body.add(answerPanel, BorderLayout.CENTER);
        feedback = Theme.label("Select or enter your answer."); body.add(feedback, BorderLayout.SOUTH);
        JPanel wrapper = new JPanel(new BorderLayout()); wrapper.setOpaque(false); wrapper.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25)); wrapper.add(body); add(wrapper, BorderLayout.CENTER);
        JButton submit = Theme.button("SUBMIT ANSWER"); submit.addActionListener(e -> checkAnswer()); JPanel bottom = new JPanel(); bottom.setOpaque(false); bottom.add(submit); add(bottom, BorderLayout.SOUTH);
        addWindowFocusListener(new WindowAdapter() { public void windowLostFocus(WindowEvent e) { tracker.recordSwitch(); } });
        timer = new javax.swing.Timer(1000, e -> { seconds--; timerLabel.setText("Time: " + seconds + "s"); if (seconds <= 0) grade(""); });
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        showQuestion(); setVisible(true);
    }
    private void showQuestion() {
        Question q = questions.get(index); progressLabel.setText("Question " + (index + 1) + " of " + questions.size() + "   |   +10 correct / -5 wrong");
        questionLabel.setText("<html>" + q.getType() + ": " + q.getPrompt() + "</html>"); answerPanel.removeAll(); group = new ButtonGroup(); textAnswer = null;
        if (q.getType() == Question.Type.MCQ) addOptions(q.getOptions());
        else if (q.getType() == Question.Type.TRUE_FALSE) addOptions(new String[]{"True", "False"});
        else { textAnswer = new JTextField(); textAnswer.setMaximumSize(new Dimension(600, 42)); textAnswer.setFont(new Font("Arial", Font.PLAIN, 18)); answerPanel.add(textAnswer); }
        feedback.setText("Take your time and think carefully."); answerPanel.revalidate(); answerPanel.repaint(); seconds = 30; timerLabel.setText("Time: 30s"); if (timer != null) timer.start();
    }
    private void addOptions(String[] options) {
        for (String option : options) { JRadioButton rb = new JRadioButton(option); rb.setFont(new Font("Arial", Font.PLAIN, 18)); rb.setForeground(Theme.WHITE); rb.setBackground(Theme.PANEL); group.add(rb); answerPanel.add(rb); }
    }
    private void checkAnswer() {
        String value = "";
        if (textAnswer != null) value = textAnswer.getText().trim();
        else if (group.getSelection() != null) value = group.getSelection().getActionCommand();
        else { for (java.util.Enumeration<AbstractButton> e = group.getElements(); e.hasMoreElements();) { AbstractButton b = e.nextElement(); if (b.isSelected()) value = b.getText(); } }
        if (value.isEmpty()) { JOptionPane.showMessageDialog(this, "Please select or enter an answer."); return; }
        grade(value);
    }
    private void grade(String value) {
        if (timer != null) timer.stop();
        Question q = questions.get(index); boolean isCorrect = value.trim().equalsIgnoreCase(q.getAnswer());
        if (isCorrect) { correct++; score += 10; earned += 10; user.addCoins(10); feedback.setText("Correct! +10 coins. " + q.getExplanation()); }
        else { wrong++; deducted += 5; user.addCoins(-5); feedback.setText("Wrong! -5 coins. Correct answer: " + q.getAnswer() + ". " + q.getExplanation()); }
        UserStore.update(user);
        int choice = JOptionPane.showConfirmDialog(this, (isCorrect ? "Correct! +10 coins\n" : "Wrong! -5 coins\nCorrect answer: " + q.getAnswer() + "\n") + q.getExplanation() + "\n\nContinue?", "Answer Explanation", JOptionPane.OK_CANCEL_OPTION, isCorrect ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) { finish(); return; }
        index++; if (index >= questions.size()) finish(); else showQuestion();
    }
    private void finish() {
        if (timer != null) timer.stop();
        user.completeQuiz(score, 0, 0); UserStore.update(user); dispose(); new Score(user, topic, questions.size(), correct, wrong, score, earned, deducted, tracker.getSwitches(), refresh);
    }
}
