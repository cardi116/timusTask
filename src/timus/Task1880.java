package timus;

import java.util.*;

public class Task1880 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Integer> common = new HashSet<>();

        int n1 = sc.nextInt();
        for (int i = 0; i < n1; i++) {
            common.add(sc.nextInt());
        }

        int n2 = sc.nextInt();
        Set<Integer> second = new HashSet<>();
        for (int i = 0; i < n2; i++) {
            int num = sc.nextInt();
            if (common.contains(num)) {
                second.add(num);
            }
        }

        int n3 = sc.nextInt();
        int count = 0;
        for (int i = 0; i < n3; i++) {
            int num = sc.nextInt();
            if (second.contains(num)) {
                count++;
            }
        }

        System.out.println(count);
    }
}