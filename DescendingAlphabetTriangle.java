import java.util.Scanner;

public class DescendingAlphabetTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = i; j >= 1; j--) {
                System.out.print((char)('A' + n - j) + " ");
            }

            System.out.println();
        }
    }
}