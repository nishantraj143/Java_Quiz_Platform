import java.util.*;

public final class QuestionBank {
    private QuestionBank() {}
    public static final List<String> TOPICS = Arrays.asList(
        "Core Java", "OOPs", "Arrays & Strings", "Exception Handling", "Collections", "Multithreading");
    public static List<Question> forTopic(String topic) {
        List<Question> all = new ArrayList<>();
        all.add(new Question("Core Java", Question.Type.MCQ, "How many primitive data types are in Java?", "8", "Java has eight primitive data types.", "6", "7", "8", "9"));
        all.add(new Question("Core Java", Question.Type.TRUE_FALSE, "Java is platform independent.", "true", "Java bytecode runs on a JVM."));
        all.add(new Question("Core Java", Question.Type.FILL_BLANK, "The keyword used to inherit a class is ____.", "extends", "A class uses extends to inherit another class."));
        all.add(new Question("Core Java", Question.Type.MATCH, "Match: int -> primitive; String -> ?", "object", "String is a class, so String values are objects."));
        all.add(new Question("OOPs", Question.Type.MCQ, "Which concept hides internal implementation?", "Encapsulation", "Encapsulation bundles data and methods and controls access.", "Inheritance", "Encapsulation", "Compilation", "Iteration"));
        all.add(new Question("OOPs", Question.Type.TRUE_FALSE, "A Java class can extend multiple classes.", "false", "Java classes support single class inheritance."));
        all.add(new Question("OOPs", Question.Type.FILL_BLANK, "An object is an instance of a ____.", "class", "A class is the blueprint for objects."));
        all.add(new Question("OOPs", Question.Type.MATCH, "Match: extends -> inheritance; implements -> ?", "interface", "A class implements an interface."));
        all.add(new Question("Arrays & Strings", Question.Type.MCQ, "Array indexing in Java starts from:", "0", "The first element is at index zero.", "-1", "0", "1", "Depends"));
        all.add(new Question("Arrays & Strings", Question.Type.TRUE_FALSE, "String objects are immutable in Java.", "true", "String content cannot be changed after creation."));
        all.add(new Question("Arrays & Strings", Question.Type.FILL_BLANK, "The property used to get array size is ____.", "length", "Arrays expose their size through the length field."));
        all.add(new Question("Arrays & Strings", Question.Type.MATCH, "Match: equals() -> content; == -> ?", "reference", "For objects, == compares references."));
        all.add(new Question("Exception Handling", Question.Type.MCQ, "Which block normally executes whether an exception occurs or not?", "finally", "The finally block is used for cleanup.", "try", "catch", "finally", "throw"));
        all.add(new Question("Exception Handling", Question.Type.TRUE_FALSE, "A catch block can handle an exception.", "true", "A matching catch block handles the thrown exception."));
        all.add(new Question("Exception Handling", Question.Type.FILL_BLANK, "The keyword used to explicitly throw an exception is ____.", "throw", "throw explicitly throws an exception."));
        all.add(new Question("Exception Handling", Question.Type.MATCH, "Match: try -> risky code; catch -> ?", "handle", "catch contains exception-handling code."));
        all.add(new Question("Collections", Question.Type.MCQ, "Which collection does not allow duplicate elements?", "Set", "Set stores unique elements.", "List", "Set", "Queue", "ArrayList"));
        all.add(new Question("Collections", Question.Type.TRUE_FALSE, "ArrayList maintains insertion order.", "true", "ArrayList preserves element order."));
        all.add(new Question("Collections", Question.Type.FILL_BLANK, "A key-value data structure in Java is called a ____.", "map", "Map stores key-value pairs."));
        all.add(new Question("Collections", Question.Type.MATCH, "Match: List -> ordered; Set -> ?", "unique", "Set contains no duplicate elements."));
        all.add(new Question("Multithreading", Question.Type.MCQ, "Which method starts a new thread?", "start()", "start() schedules a thread to execute its run method.", "run()", "start()", "sleep()", "wait()"));
        all.add(new Question("Multithreading", Question.Type.TRUE_FALSE, "Two threads can execute concurrently.", "true", "Multithreading allows concurrent execution."));
        all.add(new Question("Multithreading", Question.Type.FILL_BLANK, "The keyword used for intrinsic locking is ____.", "synchronized", "synchronized protects a critical section using a monitor lock."));
        all.add(new Question("Multithreading", Question.Type.MATCH, "Match: Thread -> execution; sleep() -> ?", "pause", "sleep pauses the current thread for a period."));
        List<Question> result = new ArrayList<>();
        for (Question q : all) if (q.getTopic().equals(topic)) result.add(q);
        Collections.shuffle(result);
        return result;
    }
}
