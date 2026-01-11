package timus;
import java.util.Scanner;
public class task2066 {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int a = in.nextInt();
            int b = in.nextInt();
            int c = in.nextInt();

            int[][] perms = {
                    {a, b, c}, {a, c, b}, {b, a, c},
                    {b, c, a}, {c, a, b}, {c, b, a}
            };

            int min = Integer.MAX_VALUE;

            for (int[] p : perms) {
                int x = p[0], y = p[1], z = p[2];

                min = Math.min(min, x + y + z);
                min = Math.min(min, x + y - z);
                min = Math.min(min, x + y * z);
                min = Math.min(min, x - y + z);
                min = Math.min(min, x - y - z);
                min = Math.min(min, x - y * z);
                min = Math.min(min, x * y + z);
                min = Math.min(min, x * y - z);
                min = Math.min(min, x * y * z);
            }

            System.out.println(min);
        }
    }

