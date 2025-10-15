import java.util.Scanner;

public class TypingSpeedTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] sentences = {
            "Java is a versatile programming language.",
            "Typing speed improves with practice.",
            "The quick brown fox jumps over the lazy dog.",
            "Programming makes problem solving fun and creative."
        };

        // Pick a random sentence
        int randomIndex = (int) (Math.random() * sentences.length);
        String sentence = sentences[randomIndex];

        System.out.println("🧠 Welcome to the Typing Speed Test Game!");
        System.out.println("------------------------------------------------");
        System.out.println("Type the following sentence as fast and accurately as you can:");
        System.out.println("\n👉 \"" + sentence + "\"");
        System.out.println("\nPress Enter when you're ready to start...");
        scanner.nextLine();

        // Start time
        long startTime = System.currentTimeMillis();

        System.out.println("Start typing below:");
        String typedSentence = scanner.nextLine();

        // End time
        long endTime = System.currentTimeMillis();

        // Calculate time taken in seconds
        double timeTaken = (endTime - startTime) / 1000.0;

        // Calculate words per minute (WPM)
        int wordCount = sentence.split(" ").length;
        double wpm = (wordCount / timeTaken) * 60;

        // Calculate accuracy
        int correctChars = 0;
        for (int i = 0; i < Math.min(sentence.length(), typedSentence.length()); i++) {
            if (sentence.charAt(i) == typedSentence.charAt(i)) {
                correctChars++;
            }
        }
        double accuracy = ((double) correctChars / sentence.length()) * 100;

        System.out.println("\n⏱️ Time Taken: " + timeTaken + " seconds");
        System.out.println("💨 Your Typing Speed: " + String.format("%.2f", wpm) + " WPM");
        System.out.println("🎯 Accuracy: " + String.format("%.2f", accuracy) + "%");

        if (accuracy > 90 && wpm > 40) {
            System.out.println("🔥 Excellent! You’re a fast and accurate typist!");
        } else if (accuracy > 70) {
            System.out.println("👍 Good job! Keep practicing to improve your speed!");
        } else {
            System.out.println("🧩 Try again — focus on accuracy first!");
        }

        System.out.println("\nThanks for playing! 👋");
        scanner.close();
    }
}
