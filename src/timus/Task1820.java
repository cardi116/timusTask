package timus;

import java.util.Scanner;

public class Task1820 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        if (n <= k) {
            System.out.println(2);
        } else {
            int sides = 2 * n;
            int time = (sides + k - 1) / k;
            System.out.println(time);
        }
    }
}