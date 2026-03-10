import java.util.Scanner;
//calculadora que solo suma
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b;

        System.out.print("Introduce el primer numero: ");
        a = sc.nextInt();

        System.out.print("Introduce el segundo numero: ");
        b = sc.nextInt();

        System.out.println("Resultado: " + (a + b));
    }
}