import java.util.Scanner;
import java.text.NumberFormat;

public class TestScoreApp {

    public static void main(String[] args) {
        // display operational messages
        System.out.println("Enter test scores that range from 0 to 100.");
        System.out.println("To end the program, enter 999.");
        System.out.println(); // print a blank line

        // initialize variables and create a Scanner object
        int scoreTotal = 0;
        int scoreCount = 0;
        int testScore = 0;
        int minScore = Integer.MAX_VALUE;
        int maxScore = Integer.MIN_VALUE;
        Scanner sc = new Scanner(System.in);

        // get a series of test scores from the user
        while (testScore != 999) {
            // get the input from the user
            System.out.print("Enter score: ");
            String input = sc.nextLine();
            testScore = Integer.parseInt(input);

            // accumulate score count and score total
            if (testScore >= 0 && testScore <= 100) {
                scoreCount += 1;
                scoreTotal += testScore;
                minScore = Math.min(minScore, testScore);
                maxScore = Math.max(maxScore, testScore);
            } else if (testScore != 999) {
                System.out.println("Invalid entry; not counted");
            }
        }

        // display the score count, score total, and average score
        double averageScore = 0.0;
        if (scoreCount > 0) {
            averageScore = (double) scoreTotal / scoreCount;
        }
        NumberFormat nf = NumberFormat.getInstance();
        nf.setMaximumFractionDigits(1);
        nf.setMinimumFractionDigits(1);
        String averageString = nf.format(averageScore);

        String message = "\n"
                + "Score count:   " + scoreCount + "\n"
                + "Score total:   " + scoreTotal + "\n"
                + "Average score: " + averageString + "\n";
        if (scoreCount > 0) {
            message += "Minimum score: " + minScore + "\n"
                    + "Maximum score: " + maxScore + "\n";
        }
        System.out.println(message);
    }
}