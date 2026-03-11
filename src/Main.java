import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> dynamicArray = new ArrayList<>();

        System.out.println("Введите целые числа:");

        while (scanner.hasNextInt()) {
            dynamicArray.add(scanner.nextInt());
        }

        scanner.close();

        System.out.println("Ваш массив: " + dynamicArray);


        int sumEven = 0;
        for (int num : dynamicArray) {
            if (num % 2 == 0) {
                sumEven += num;
            }
        }

        System.out.println("Сумма чётных элементов: " + sumEven);
    }
}
