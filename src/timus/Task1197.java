package timus;

import java.util.Scanner;

public class Task1197 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            String pos = sc.next();
            int col = pos.charAt(0) - 'a' + 1;
            int row = pos.charAt(1) - '0';

            int moves = 0;

            int[][] steps = {
                    {-2, -1}, {-2, 1},
                    {-1, -2}, {-1, 2},
                    {1, -2}, {1, 2},
                    {2, -1}, {2, 1}
            };

            for (int[] step : steps) {
                int newRow = row + step[0];
                int newCol = col + step[1];

                if (newRow >= 1 && newRow <= 8 && newCol >= 1 && newCol <= 8) {
                    moves++;
                }
            }

            System.out.println(moves);
        }
    }
}