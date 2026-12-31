import java.util.Scanner;

public class AlphabetNumberFloyd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        int num = 1;
        char ch = 'A';

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                if (num % 2 == 0) {
                    System.out.print(ch + " ");
                    ch++;
                } else {
                    System.out.print(num + " ");
                }

                num++;
            }

            System.out.println();
        }

        sc.close();
    }
}