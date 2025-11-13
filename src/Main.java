import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();

            int[] candies = new int[n];
            int min = Integer.MAX_VALUE;

            for (int j = 0; j < n; j++) {
                candies[j] = scanner.nextInt();
                if (candies[j] < min) {
                    min = candies[j];
                }
            }

            int totalToRemove = 0;
            for (int j = 0; j < n; j++) {
                totalToRemove += candies[j] - min;
            }
            System.out.println(totalToRemove);
        }

        scanner.close();
    }
}