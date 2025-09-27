/*
 * Week 4 Assignment — Arrays, Loops, and Methods
 * Author: Daniil
 *
 * Notes for Eclipse:
 * - File name MUST be: Week4Assignment.java
 * - Do NOT include a package line unless your project uses one.
 *   If you made a package (e.g., week4), then include:  package week4;
 */

package week4; // <-- remove this line if no package is used in the project

public class Week4Assignment {

    public static void main(String[] args) {

        System.out.println("=== Week 4 Assignment Output ===\n");

        // ----------------------------
        // 1) Create an array of int called ages
        // ----------------------------
        int[] ages = { 3, 9, 23, 64, 2, 8, 28, 93 };

        // 1a) Subtract last element − first element dynamically
        int lastMinusFirst = ages[ages.length - 1] - ages[0];
        System.out.println("1a) ages[last] - ages[first] = " + lastMinusFirst);

        // 1b) Create ages2 with 9 ints and repeat subtraction
        int[] ages2 = { 5, 12, 19, 7, 34, 21, 2, 88, 101 };
        int lastMinusFirst2 = ages2[ages2.length - 1] - ages2[0];
        System.out.println("1b) ages2[last] - ages2[first] = " + lastMinusFirst2
                + "  (dynamic indexing works for any length)");

        // 1c) Use a loop to calculate average of ages
        int sumAges = 0;
        for (int age : ages) sumAges += age;
        double averageAge = (double) sumAges / ages.length;
        System.out.println("1c) Average age (ages[]) = " + averageAge);

        // ----------------------------
        // 2) Create an array of String called names
        // ----------------------------
        String[] names = { "Sam", "Tommy", "Tim", "Sally", "Buck", "Bob" };

        // 2a) Use a loop to calculate average letters per name
        int totalLetters = 0;
        for (String name : names) totalLetters += name.length();
        double avgLetters = (double) totalLetters / names.length;
        System.out.println("2a) Average letters per name = " + avgLetters);

        // 2b) Concatenate all names separated by spaces
        StringBuilder allNames = new StringBuilder();
        for (int i = 0; i < names.length; i++) {
            allNames.append(names[i]);
            if (i < names.length - 1) allNames.append(" ");
        }
        System.out.println("2b) Concatenated names: " + allNames);

        // ----------------------------
        // 3) How to access last element of any array
        // ----------------------------
        System.out.println("3) Last element of ages = " + ages[ages.length - 1]);

        // ----------------------------
        // 4) How to access first element of any array
        // ----------------------------
        System.out.println("4) First element of names = " + names[0]);

        // ----------------------------
        // 5) Create a new array nameLengths and store length of each name
        // ----------------------------
        int[] nameLengths = new int[names.length];
        for (int i = 0; i < names.length; i++) {
            nameLengths[i] = names[i].length();
        }
        System.out.print("5) nameLengths: ");
        for (int len : nameLengths) System.out.print(len + " ");
        System.out.println();

        // ----------------------------
        // 6) Use a loop to calculate the sum of all elements in nameLengths
        // ----------------------------
        int sumNameLengths = 0;
        for (int len : nameLengths) sumNameLengths += len;
        System.out.println("6) Sum of nameLengths = " + sumNameLengths);

        // ----------------------------
        // 7) Method that repeats a word n times
        // ----------------------------
        System.out.println("7) repeatWord(\"Hello\", 3) = " + repeatWord("Hello", 3));

        // ----------------------------
        // 8) Method that returns full name
        // ----------------------------
        System.out.println("8) fullName(\"Daniil\", \"Makarov\") = " + fullName("Daniil", "Makarov"));

        // ----------------------------
        // 9) Method that checks if sum of ints > 100
        // ----------------------------
        int[] nums1 = { 10, 20, 30, 40, 5 }; // sum = 105
        int[] nums2 = { 10, 20, 30, 39 };    // sum = 99
        System.out.println("9) isSumGreaterThan100(nums1) = " + isSumGreaterThan100(nums1));
        System.out.println("9) isSumGreaterThan100(nums2) = " + isSumGreaterThan100(nums2));

        // ----------------------------
        // 10) Method that returns average of a double array
        // ----------------------------
        double[] doubles1 = { 5.0, 7.0, 9.0, 11.0 };
        System.out.println("10) average(doubles1) = " + average(doubles1));

        // ----------------------------
        // 11) Method that compares averages of two double arrays
        // ----------------------------
        double[] teamA = { 70.5, 80.0, 90.5 };
        double[] teamB = { 60.0, 75.0, 85.0 };
        System.out.println("11) isFirstAverageGreater(teamA, teamB) = " + isFirstAverageGreater(teamA, teamB));

        // ----------------------------
        // 12) Method that checks drink condition
        // ----------------------------
        System.out.println("12) willBuyDrink(true, 12.00) = " + willBuyDrink(true, 12.00));

        // ----------------------------
        // 13) Custom method: isPalindrome
        // ----------------------------
        String test1 = "racecar";
        String test2 = "Never odd or even";
        String test3 = "hello";
        System.out.println("13) isPalindrome(\"" + test1 + "\") = " + isPalindrome(test1));
        System.out.println("13) isPalindrome(\"" + test2 + "\") = " + isPalindrome(test2));
        System.out.println("13) isPalindrome(\"" + test3 + "\") = " + isPalindrome(test3));

        System.out.println("\n=== End of Program ===");
    }

    // ===== Methods for steps 7–13 =====

    // 7) Repeats a word n times
    public static String repeatWord(String word, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(word);
        return sb.toString();
    }

    // 8) Returns full name
    public static String fullName(String firstName, String lastName) {
        return firstName + " " + lastName;
    }

    // 9) Returns true if sum of ints > 100
    public static boolean isSumGreaterThan100(int[] numbers) {
        int sum = 0;
        for (int n : numbers) sum += n;
        return sum > 100;
    }

    // 10) Returns average of a double array
    public static double average(double[] numbers) {
        if (numbers.length == 0) return 0.0;
        double sum = 0.0;
        for (double d : numbers) sum += d;
        return sum / numbers.length;
    }

    // 11) Returns true if first array’s average > second array’s average
    public static boolean isFirstAverageGreater(double[] first, double[] second) {
        return average(first) > average(second);
    }

    // 12) Returns true if it’s hot and moneyInPocket > 10.50
    public static boolean willBuyDrink(boolean isHotOutside, double moneyInPocket) {
        return isHotOutside && moneyInPocket > 10.50;
    }

    // 13) Custom method: isPalindrome
    public static boolean isPalindrome(String s) {
        String cleaned = s.replace(" ", "").toLowerCase();
        int left = 0, right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}
