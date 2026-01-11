package timus;

import java.util.Scanner;

public class Task1787 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int k = scanner.nextInt();
        int n = scanner.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        int currentJam = 0;

        for (int i = 0; i < n; i++) {

            currentJam += a[i];

            if (currentJam >= k) {
                currentJam -= k;
            } else {
                currentJam = 0;
            }
        }

        System.out.println(currentJam);

        scanner.close();
    }
}