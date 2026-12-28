import java.util.Scanner;

public class Marks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] marks = new int[5];

        for (int i = 0; i < marks.length; i++) {
            while (true) {
                System.out.print("Mark " + (i + 1) + " (0-100): ");
                try {
                    marks[i] = Integer.parseInt(input.nextLine().trim());
                    if (marks[i] >= 0 && marks[i] <= 100) {
                        break;
                    }
                } catch (NumberFormatException e) {
                    // not a number, so ask again
                }
                System.out.println("Enter a whole number from 0 to 100");
            }
        }

        int total = 0;
        int highest = marks[0];
        boolean pass = true;

        for (int mark : marks) {
            total += mark;
            highest = Math.max(highest, mark);
            if (mark < 40) {
                pass = false;
            }
        }

        System.out.println("Total: " + total);
        System.out.println("Average: " + total / 5.0);
        System.out.println("Highest: " + highest);
        System.out.println(pass ? "Pass" : "Fail");
    }
}
