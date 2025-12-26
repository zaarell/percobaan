import java.util.Scanner;

public class GenapGanjil {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan sebuah bilangan bulat: ");


        int n = scanner.nextInt();

        if (n % 2 == 0) {
            System.out.println(n + " adalah bilangan GENAP.");
        } else {
            System.out.println(n + " adalah bilangan GANJIL.");
        }

        scanner.close();
    }
}

