package timus;

import java.util.Scanner;

public class Task1209 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            long k = sc.nextLong();

            double sqrtVal = Math.sqrt(8.0 * k - 7);
            if (Math.abs(sqrtVal - Math.floor(sqrtVal)) < 1e-12) {
                result.append("1 ");
            } else {
                result.append("0 ");
            }
        }
        if (result.length() > 0) {
            result.setLength(result.length() - 1);
        }
        System.out.println(result);
    }
}