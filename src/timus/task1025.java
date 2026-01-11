package timus;

import java.util.Arrays;
import java.util.Scanner;
public class task1025 {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);

            int K = in.nextInt();

            int[] groups = new int[K];
            for (int i = 0; i < K; i++) {
                groups[i] = in.nextInt();
            }

            Arrays.sort(groups);

            int needGroups = K / 2 + 1;

            int totalVoters = 0;
            for (int i = 0; i < needGroups; i++) {

                totalVoters += groups[i] / 2 + 1;
            }

            System.out.println(totalVoters);

            in.close();
        }
}

