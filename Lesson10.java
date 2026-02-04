package homework;

import java.util.Scanner;

public class Lesson10 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Введите целое число для вычисления квадрата: ");   //  Квадрат числа
        int number = scanner.nextInt();
        printSquare(number);


        System.out.print("Введите радиус цилиндра: ");  //  Объём цилиндра
        double radius = scanner.nextDouble();

        System.out.print("Введите высоту цилиндра: ");
        double height = scanner.nextDouble();

        double volume = calculateCylinderVolume(radius, height);
        System.out.println("Объём цилиндра: " + volume);


        System.out.print("Введите размер массива: ");    //  Сумма элементов массива
        int size = scanner.nextInt();

        int[] array = new int[size];
        System.out.println("Введите элементы массива:");

        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }

        int sum = sumArray(array);
        System.out.println("Сумма элементов массива: " + sum);


        scanner.nextLine();                    // очистка буфера!!
        System.out.print("Введите строку: "); //  Строка в обратном порядке
        String text = scanner.nextLine();

        String reversed = reverseString(text);
        System.out.println("Строка в обратном порядке: " + reversed);


        System.out.print("Введите число a: ");  //  a^b
        int a = scanner.nextInt();

        System.out.print("Введите степень b: ");
        int b = scanner.nextInt();

        int powerResult = power(a, b);
        System.out.println(a + "^" + b + " = " + powerResult);


        scanner.nextLine();                        // очистка буфера
        System.out.print("Введите текст: ");      // Вывод текста n раз
        String repeatText = scanner.nextLine();

        System.out.print("Введите количество повторений: ");
        int n = scanner.nextInt();

        printTextNTimes(n, repeatText);

        scanner.close();   //хорошая практика
    }

    // 1. Метод, выводящий квадрат числа
    public static void printSquare(int number) {
        int square = number * number;
        System.out.println("Квадрат числа " + number + " = " + square);
    }


    // 2. Метод, возвращающий объём цилиндра

    public static double calculateCylinderVolume(double radius, double height) {
        return Math.PI * radius * radius * height;
    }

    // 3. Метод для вычисления суммы массива
    public static int sumArray(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }


    // 4. Метод для переворота строки
    public static String reverseString(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return reversed;
    }


    // 5. Метод для вычисления a^b
    public static int power(int a, int b) {
        int result = 1;
        for (int i = 0; i < b; i++) {
            result *= a;
        }
        return result;
    }


    // 6. Метод, выводящий текст n раз
    public static void printTextNTimes(int n, String text) {
        for (int i = 0; i < n; i++) {
            System.out.println(text);
        }
    }




}



