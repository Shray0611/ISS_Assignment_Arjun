package corejava.stringsarrays;
import java.util.Arrays;

public class StringArray{
    public void demonstrateStrings(String input) {
        System.out.println("Original: " + input);
        System.out.println("Length: " + input.length());
        System.out.println("Uppercase: " + input.toUpperCase());
        System.out.println("Trimmed: " + input.trim());
        System.out.println("Contains 'Java': " + input.contains("Java"));
        System.out.println("Replaced: " + input.replace("Java", "Core Java"));

        StringBuilder reversed = new StringBuilder(input.trim()).reverse();
        System.out.println("Reversed: " + reversed);
    }

    public void demonstrateArrays(int[] scores) {
        System.out.println("Original array: " + Arrays.toString(scores));

        int[] sortedScores = scores.clone();
        Arrays.sort(sortedScores);
        System.out.println("Sorted array: " + Arrays.toString(sortedScores));

        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        System.out.println("Average score: " + (sum / (double) scores.length));

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println("2D Matrix:");
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}