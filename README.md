# Java Quiz Platform

A Java Swing desktop application for topic-wise Java quizzes, coding lessons and a simple coin/reward system.

## Features
- Register and log in with email/password (passwords are SHA-256 hashed in this local demo).
- New accounts receive 1,000 welcome coins.
- Dashboard with Quiz, Coding Academy, Refer & Earn, and Profile/Focus Report.
- Six topic folders and four question formats: MCQ, True/False, Fill in the Blanks, and Match.
- 30-second question timer; +10 coins for a correct answer and -5 for an incorrect answer.
- Result summary and locally saved account data.
- Focus tracking counts when the application window loses focus. It does not monitor other apps or websites.

## Requirements
- JDK 17 or later (JDK 21/26 also works).
- No external libraries are required.

## Run in VS Code or terminal
From the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

On macOS, open Terminal in this folder and run the same commands. In VS Code, open the project folder and run `Main.java` with the Java extension pack.

## Data
User records are stored locally in `data/users.ser`. This is a classroom demonstration, not a production authentication system. Do not use real passwords or sensitive information. Delete this file to reset demo accounts.

## Change the project
- Colours and common UI styles: `src/Theme.java`
- Topics and quiz questions: `src/QuestionBank.java`
- Reward amounts: `src/Quiz.java` and `src/CodingAcademy.java`
- Lessons: `src/CodingAcademy.java`

## Team contribution suggestion
1. Quiz content and scoring: `Question.java`, `QuestionBank.java`, `Quiz.java`, `Score.java`
2. User and reward system: `User.java`, `UserStore.java`, `login.java`, `Referral.java`
3. UI and learning content: `Theme.java`, `Dashboard.java`, `CodingAcademy.java`, `Profile.java`
4. Integration and testing: `Main.java`, `FocusTracker.java`, README, testing and GitHub integration
