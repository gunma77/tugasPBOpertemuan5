import java.util.Scanner;

public class nomor3 {

    static void hitungPBB(int a, int b) {
        int pbb = 1;

        int min = Math.min(a, b);

        for (int i = 1; i <= min; i++) {
            if (a % i == 0 && b % i == 0) {
                pbb = i;
            }
        }

        System.out.println("PBB dari " + a + " dan " + b + " adalah: " + pbb);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan a: ");
        int a = input.nextInt();

        System.out.print("Masukkan bilangan b: ");
        int b = input.nextInt();

        hitungPBB(a, b);

        input.close();
    }
}