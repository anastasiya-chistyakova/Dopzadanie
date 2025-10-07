import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int n = scanner.nextInt();

        int[] num = new int[n];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < n; i++) {
            num[i] = scanner.nextInt();
        }

        Integer majority = findMajority(num);

        if (majority != null) {
            System.out.println("Мажоритарное число: " + majority);
        }
    }

    public static Integer findMajority(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int c = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    c++;
                }
            }
            if (c > arr.length / 2) {
                return arr[i];
            }
        }
        return null;
    }
}