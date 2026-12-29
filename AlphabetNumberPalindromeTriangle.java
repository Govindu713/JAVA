import java.util.Scanner;

public class AlphabetNumberPalindromeTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.print((char)('A' + i - 1) + " ");

            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }

            for (int j = 2; j < i; j++) {
                System.out.print(j + " ");
            }

            if (i > 1) {
                System.out.print((char)('A' + i - 1));
            }

            System.out.println();
        }
    }
}