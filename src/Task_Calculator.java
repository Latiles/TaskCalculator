import java.util.Scanner;
public class Task_Calculator {
    public Task_Calculator() {
    }
    static int multy(int a, int b) {
        return a * b;
    }
    static int divis(int a, int b) {
        return a / b;
    }
    static int subt(int a, int b) {
        return a - b;
    }
    static int addi(int a, int b) {
        return a + b;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("First number:");
        int a = sc.nextInt();
        System.out.print("Second number: ");
        int b = sc.nextInt();
        System.out.println("1- Multiplication");
        System.out.println("2- Division");
        System.out.println("3- Subtraction");
        System.out.println("4- Addition");
        int num3 = sc.nextInt();
        if (num3 == 1) {
            System.out.println(multy(a, b));
        } else if (num3 == 2) {
            if (b != 0) {
                System.out.println(divis(a, b));
            } else {
                System.out.println("Infinity");
            }
        } else if (num3 == 3) {
            System.out.println(subt(a, b));
        } else if (num3 == 4) {
            System.out.println(addi(a, b));
        } else {
            System.out.println("Error");
        }
    }
}