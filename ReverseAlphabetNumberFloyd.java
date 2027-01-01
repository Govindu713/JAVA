import java.util.Scanner;

public class ReverseAlphabetNumberFloyd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        char ch = 'A';
        int num = 1;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                if (i % 2 == 1) {
                    System.out.print(ch + " ");
                    ch++;
                } else {
                    System.out.print(num + " ");
                    num++;
                }
            }

            System.out.println();
        }
    }
}