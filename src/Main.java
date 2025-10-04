import java.util.Scanner;

public  class Main {

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
    }

    public static void task1() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Привет,как тебя зовут?");

        String name = scanner.nextLine();
        System.out.println("Привет " + name + "!");

        Scanner a = new Scanner(System.in);
        System.out.println("Сколько тебе лет?");

        String w = scanner.nextLine();
        System.out.println("Мне " + w + "!");
    }

    public static void task2() {
        Scanner a1 = new Scanner(System.in);
        System.out.println("Первое число:");
        int a2 = a1.nextInt();

        Scanner b1 = new Scanner(System.in);
        System.out.println("Выбери действие:");
        String b2 = b1.nextLine();

        Scanner c1 = new Scanner(System.in);
        System.out.println("Второе число:");
        int c2 = c1.nextInt();

        int d;
        switch (b2) {
            case "+":
                d = a2+c2;
                break;
            case "-":
                d = a2-c2;
                break;
            case "*":
                d = a2*c2;
                break;
            case "/":
                d = a2/c2;
                break;
            default:
                d=0;
        }
        System.out.println(a2 + " " + b2 + " " + c2 + " = " + d);
    }

    public static void task3() {
        Scanner a1 = new Scanner(System.in);
        System.out.println("Введите число:");
        int a2 = a1.nextInt();
        if (a2%2==0) {
            System.out.println("Число чётное!");
        } else {
            System.out.println("Число нечётное!");
        }
    }

    public static void task4() {
        Scanner a1 = new Scanner(System.in);
        System.out.println("Введите n:");
        int a2 = a1.nextInt();
        for (int i = 0; i <= a2; i++) {
            if (i%2==0) {
                System.out.println(i);
            }
        }
    }
    public static void task5() {
        Scanner a1 = new Scanner(System.in);
        System.out.println("Введите число:");
        int a2 = a1.nextInt();
    }
}