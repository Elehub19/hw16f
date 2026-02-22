//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1" + "\n");
        for (int i = 1; i <= 10; i++) {
            System.out.println("i = " + i);
        }
        System.out.println("\n");

        System.out.println("Задача 2" + "\n");
        for (int i = 10; i > 0; i--) {
            System.out.println("i = " + i);
        }
        System.out.println("\n");

        System.out.println("Задача 3" + "\n");
        for (int i = 0; i <= 17; i = i + 2) {
            System.out.println("i = " + i);
        }
        System.out.println("\n");

        System.out.println("Задача 4" + "\n");
        for (int i = 10; i >= -10; i--) {
            System.out.println("i = " + i);
        }
        System.out.println("\n");

        System.out.println("Задача 5" + "\n");
        for (int i = 1904; i <= 2096; i = i + 4) {
            System.out.println(i + " год является високосным");
        }
        System.out.println("\n");

        System.out.println("Задача 6" + "\n");
        for (int i = 7; i <= 98; i = i + 7) {
            System.out.println("i = " + i);
        }
        System.out.println("\n");

        System.out.println("Задача 7" + "\n");
        for (int i = 1; i <= 512; i = i * 2) {
            System.out.println("i = " + i);
        }
        System.out.println("\n");

        System.out.println("Задача 8" + "\n");
        int deposit = 29000;
        int total = 0;
        for (int i = 1; i <= 12; i++) {
            total += deposit;
            System.out.println("Месяц " + i + ", сумма накоплений равна " +  total + " рублей");
        }
        System.out.println("\n");

        System.out.println("Задача 9" + "\n");
        int deposit1 = 29000;
        int total1 = 0;
        for (int i = 1; i <= 12; i++) {
            total1 += deposit1 + total1/100;
            System.out.println("Месяц " + i + ", сумма накоплений равна " +  total1 + " рублей");
        }
        System.out.println("\n");

        System.out.println("Задача 10" + "\n");
        int result = 0;
        for (int i = 1; i <= 10; i++) {
            result = i * 2;
            System.out.println("2 * " + i + " = " + result);
        }
    }
}
