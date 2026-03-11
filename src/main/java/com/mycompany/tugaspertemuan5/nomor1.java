import java.util.Scanner;

public class nomor1 {

    static void cetakTeks(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println("Saya senang belajar bahasa Java");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai N: ");
        int n = input.nextInt();

        cetakTeks(n);

        input.close();
    }
}