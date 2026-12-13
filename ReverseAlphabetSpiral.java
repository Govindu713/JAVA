import java.util.Scanner;

public class ReverseAlphabetSpiral {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        char[][] a = new char[n][n];
        char ch = (char)('A' + n * n - 1);

        int top = 0, bottom = n - 1;
        int left = 0, right = n - 1;

        while (top <= bottom && left <= right) {

            for (int j = left; j <= right; j++)
                a[top][j] = ch--;
            top++;

            for (int i = top; i <= bottom; i++)
                a[i][right] = ch--;
            right--;

            for (int j = right; j >= left; j--)
                a[bottom][j] = ch--;
            bottom--;

            for (int i = bottom; i >= top; i--)
                a[i][left] = ch--;
            left++;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}