import java.util.Scanner;

public class nomor2 {

    static void hitungGenap(int batasAwal, int batasAkhir) {
        int jumlah = 0;

        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 == 0) {
                jumlah++;
            }
        }

        System.out.println("Jumlah bilangan genap: " + jumlah);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();

        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt();

        hitungGenap(batasAwal, batasAkhir);

        input.close();
    }
}