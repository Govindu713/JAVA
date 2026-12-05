import java.util.Scanner;

public class HollowAlphabetSquare {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {

                if (i == 1 || i == n) {
                    System.out.print((char)('A' + j - 1) + " ");
                }
                else if (j == 1 || j == n) {
                    System.out.print((char)('A' + i - 1) + " ");
                }
                else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}