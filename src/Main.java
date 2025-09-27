import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

         /*задание 7 (Дописать аналоги нашего калькулятора так,
        чтобы они могли считать сумму, разность и частное двух чисел)
         */
        System.out.println("Калькулятор сложения");
        System.out.println("введите первое число:");
        int a = new Scanner(System.in).nextInt();
        System.out.println("введите второе число:");
        int b = new Scanner(System.in).nextInt();
        System.out.println(a + " + " + b + " = " + (a + b));

        System.out.println("Калькулятор вычитания");
        System.out.println("введите первое число:");
        int x = new Scanner(System.in).nextInt();
        System.out.println("введите второе число:");
        int z = new Scanner(System.in).nextInt();
        System.out.println(x + " - " + z + " = " + (x - z));

        System.out.println("Калькулятор деления");
        System.out.println("введите первое число:");
        int q = new Scanner(System.in).nextInt();
        System.out.println("введите второе число:");
        int w = new Scanner(System.in).nextInt();
        System.out.println(q + " / " + w + " = " + (q / w));

        //задание 8 Сделать так, чтобы все наши калькуляторы могли работать как с целыми числами, так и с дробными
        System.out.println("Калькулятор сложения");
        System.out.println("введите первое число:");
        double da = new Scanner(System.in).nextDouble();
        System.out.println("введите второе число:");
        double db = new Scanner(System.in).nextDouble();
        System.out.println(da + " + " + db + " = " + (da + db));

        System.out.println("Калькулятор вычитания");
        System.out.println("введите первое число:");
        double dx = new Scanner(System.in).nextDouble();
        System.out.println("введите второе число:");
        double dz = new Scanner(System.in).nextDouble();
        System.out.println(dx + " - " + dz + " = " + (dx - dz));

        System.out.println("Калькулятор деления");
        System.out.println("введите первое число:");
        double dq = new Scanner(System.in).nextDouble();
        System.out.println("введите второе число:");
        double dw = new Scanner(System.in).nextDouble();
        System.out.println(dq + " / " + dw + " = " + (dq / dw));

    }

}
