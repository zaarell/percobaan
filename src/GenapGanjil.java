import java.util.Scanner;

public class GenapGanjil {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan sebuah bilangan bulat: ");
        // membaca input sebagai integer dari pengguna
        int n = scanner.nextInt();

        // cek sisa pembagian n oleh 2
        if (n % 2 == 0) {
            System.out.println(n + " adalah bilangan GENAP.");
        } else {
            System.out.println(n + " adalah bilangan GANJIL.");
        }

        scanner.close();
    }
}

