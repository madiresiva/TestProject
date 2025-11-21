// java
// `src/Main.java`
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n = 10;
        if (args.length > 0) {
            try {
                n = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Inval id number, using default 10");
            }
        } else {
            System.out.print("Enter number of terms: ");
            Scanner sc = new Scanner(System.in);
            if (sc.hasNextInt()) {
                n = sc.nextInt();
            } else {
                System.err.println("Invalid input, using default 10");
            }
            // do not close Scanner(System.in) if the app may use System.in later
        }

        if (n <= 0) {
            System.out.println("No terms to display.");
            return;
        }

        long a = 0, b = 1;
        System.out.println("Fibonacci series (" + n + " terms):");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + (i < n ? " " : ""));
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}
