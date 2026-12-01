import java.util.Scanner;

public class ReverseAlphabetPyramid {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            // Print spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            // Print alphabets
            for (int j = n - i + 1; j <= n; j++) {
                System.out.print((char)('A' + j - 1) + " ");
            }

            System.out.println();
        }
    }
}