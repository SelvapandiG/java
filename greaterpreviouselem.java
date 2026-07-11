import java.util.Scanner;

public class greaterpreviouselem {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();
        int a[] = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = s.nextInt();
        }

        System.out.print(a[0] + " ");
        int k = a[0];

        for (int i = 1; i < n; i++) {
            if (k <a[i]) {
                System.out.print(a[i] + " ");
                k = a[i];
            }
        }
    }
}