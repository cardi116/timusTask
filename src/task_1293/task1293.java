package task_1293;
import java.util.Scanner;

public class task1293 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int N = in.nextInt();
        int A = in.nextInt();
        int B = in.nextInt();

        // Площадь одной панели с двух сторон
        int areaPerPanel = 2 * A * B;

        // Общая площадь всех панелей
        int totalArea = N * areaPerPanel;

        System.out.println(totalArea);

        in.close();
    }
}

