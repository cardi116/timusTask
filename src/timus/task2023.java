package timus;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class task2023 {;
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            sc.nextLine();

            Map<String, Integer> map = new HashMap<>();

            String[] s0 = {"Alice", "Ariel", "Aurora", "Phil", "Peter", "Olaf",
                    "Phoebus", "Ralph", "Robin"};
            for (String s : s0) map.put(s, 0);

            String[] s1 = {"Bambi", "Belle", "Bolt", "Mulan", "Mowgli", "Mickey",
                    "Silver", "Simba", "Stitch"};
            for (String s : s1) map.put(s, 1);

            String[] s2 = {"Dumbo", "Genie", "Jiminy", "Kuzko", "Kida", "Kenai",
                    "Tarzan", "Tiana", "Winnie"};
            for (String s : s2) map.put(s, 2);

            int pos = 0, steps = 0;

            for (int i = 0; i < n; i++) {
                String name = sc.nextLine();
                int target = map.get(name);
                steps += Math.abs(target - pos);
                pos = target;
            }

            System.out.println(steps);
        }
    }

