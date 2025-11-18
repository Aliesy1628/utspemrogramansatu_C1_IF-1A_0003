import java.util.Scanner;

public class UTSsoal1 {

    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);
        double gajiBersih;
        double gajiPokok, tunjanganTransport, tunjanganMakan, gajiPemotongan;

        System.out.println("Perhitungan gaji bersih per bulan");
        System.out.println("Masukkan Gaji Pokok : ");
        gajiPokok = ns.nextInt();
        System.out.println("Masukkan Tunjangan Transport : ");
        tunjanganTransport = ns.nextInt();
        System.out.println("Masukkan Tunjangan Makan : ");
        tunjanganMakan = ns.nextInt();

        gajiPemotongan = gajiPokok - (gajiPokok * 0.1);
        System.out.println("Gaji pokok dikurangi biaya kesehatan : " + gajiPemotongan);

        gajiBersih = gajiPemotongan + tunjanganMakan + tunjanganTransport;
        System.out.println("Gaji bersih yang diperoleh adalah : " + gajiBersih);

        ns.close();
    }
}