import java.util.Scanner;

public class AlphabetNumberReversePyramid {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.print((char)('A' + i - 1) + " ");

            for (int j = 1; j <= n - i; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }
}