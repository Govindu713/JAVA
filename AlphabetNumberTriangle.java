import java.util.Scanner;

public class AlphabetNumberTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        int num = 1;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                if (i % 2 == 0) {
                    System.out.print((char)('A' + j - 1) + " ");
                } else {
                    System.out.print(num + " ");
                    num++;
                }
            }

            System.out.println();
        }
    }
}