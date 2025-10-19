import java.util.Scanner;

public class ConcaveMirror {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // (i) Accept object distance (u) and image distance (v)
        System.out.print("Enter the object distance (u) in cm: ");
        double u = input.nextDouble();

        System.out.print("Enter the image distance (v) in cm: ");
        double v = input.nextDouble();

        // Make u negative for concave mirror
        u = -Math.abs(u);

        // (ii) Calculate focal length using the mirror formula: 1/f = 1/v + 1/u
        double f = 1 / ((1 / v) + (1 / u));

        // (iii) Display focal length and check acceptability
        System.out.printf("Calculated focal length (f): %.2f cm%n", f);

        if (f >= 21.0 && f <= 25.0) {
            System.out.println("The mirror is acceptable (focal length within range).");
        } else {
            System.out.println("The mirror is NOT acceptable (focal length out of range).");
        }

        input.close();
    }
}
