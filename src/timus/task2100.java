package timus;
import java.util.Scanner;
public class task2100 {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);

            int n = Integer.parseInt(in.nextLine());
            int gos = 2;

            for (int i = 0; i < n; i++) {
                String line = in.nextLine().trim();
                gos++;

                if (line.endsWith("+one")) {
                    gos++;
                }
            }

            if (gos == 13) {
                gos++;
            }

            // Стоимость
            int cost = gos * 100;

            System.out.println(cost);

            in.close();
        }
    }

