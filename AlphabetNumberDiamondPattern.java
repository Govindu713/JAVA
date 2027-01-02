import java.util.Scanner;

public class AlphabetNumberDiamondPattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            printRow(i, n);
        }

        for (int i = n - 1; i >= 1; i--) {
            printRow(i, n);
        }

        sc.close();
    }

    static void printRow(int i, int n) {

        for (int j = 1; j <= n - i; j++) {
            System.out.print("  ");
        }

        for (int j = i - 1; j >= 1; j--) {
            System.out.print(j + " ");
        }

        System.out.print((char)('A' + i - 1) + " ");

        for (int j = 1; j < i; j++) {
            System.out.print(j + " ");
        }

        System.out.println();
    }
}