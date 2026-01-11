package timus;
import java.util.Scanner;

public class Task1877 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String code1 = scanner.nextLine().trim();
        String code2 = scanner.nextLine().trim();

        if (code1.length() != 4 || code2.length() != 4) {
            System.out.println("no");
            return;
        }

        int currentCode = 0; // начинаем с 0000
        boolean hacked = false;

        for (int day = 1; day <= 10000; day++) {

            boolean isFirstLockToday = (day % 2 == 1);

            String currentCodeStr = String.format("%04d", currentCode);

            if (isFirstLockToday && currentCodeStr.equals(code1)) {
                hacked = true;
                break;
            }
            if (!isFirstLockToday && currentCodeStr.equals(code2)) {
                hacked = true;
                break;
            }


            currentCode++;
            if (currentCode > 9999) {

                break;
            }
        }

        System.out.println(hacked ? "yes" : "no");
        scanner.close();
    }
}