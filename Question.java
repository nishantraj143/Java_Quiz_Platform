public class Question {
    public enum Type { MCQ, TRUE_FALSE, FILL_BLANK, MATCH }
    private final String topic, prompt, answer, explanation;
    private final String[] options;
    private final Type type;
    public Question(String topic, Type type, String prompt, String answer, String explanation, String... options) {
        this.topic = topic; this.type = type; this.prompt = prompt; this.answer = answer;
        this.explanation = explanation; this.options = options;
    }
    public String getTopic() { return topic; }
    public Type getType() { return type; }
    public String getPrompt() { return prompt; }
    public String getAnswer() { return answer; }
    public String getExplanation() { return explanation; }
    public String[] getOptions() { return options; }
}
