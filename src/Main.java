public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Целое число " + i);
        }
        System.out.println("Задание 2");
        for (int i = 10; i >= 1; i--) {
            System.out.println("Целое число в обратном порядке" + i);
        }
        System.out.println("Задание 3");
        for (int i = 0; i <= 17; i += 2) {
            System.out.println("Четное число " + i);
        }
        System.out.println("Задание 4");
        for (int i = 10; i >= -10; i--) {
            System.out.println("От бо́льшего числа к меньшему " + i);
        }
        System.out.println("Задание 5");
        for (int i = 1904; i <= 2096; i += 4) {
            System.out.println("Год является високосным " + i);
        }
        System.out.println("Задание 6");
        for (int i = 7; i <= 98; i += 7) {
            System.out.print(i + (i < 98 ? ", " : ""));
        }
        System.out.println('\n' + "Задание 7");
        for (int i = 1; i <= 512; i *= 2) {
            System.out.print(i + (i < 512 ? ", " : ""));

        }

        System.out.println('\n' + "Задание 8");
        int salary = 29000;
        int total = 0;
        for (int i = 1; i <= 12; i++) {
            total = total + salary;
            System.out.print("Месяц " + i + ", сумма накоплений равна " + total + "  рублей" + '\n');

        }
        System.out.println("Задание 9");
        int salaryMonth = 29000;
        int totalAmount = 0;
        for (int i = 1; i <= 12; i++) {
            totalAmount = totalAmount + salaryMonth;
            System.out.print("Месяц " + i + ", сумма накоплений равна " + totalAmount + "  рублей" + '\n');
            totalAmount = totalAmount + salaryMonth / 100;

        }
        System.out.println("Задание 10");
        for (int i = 1; i <= 10; i++) {
            System.out.println("2*" + i + "=" + 2 * i);
        }


    }
}