//Kode soal C1
//Muhammad Ahzar Fahrezi (3012510003)

import java.util.Scanner;

public class UTSsoal2 {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);
        String ulang;
        do  {
            double gajiBersihBulanan, gajiPertahun;
            double gajiPokok, tunjanganTransport, tunjanganMakan, gajiPemotongan,potonganKesehatan;
            double potonganKesehatanPertahun;
            int pilihan;
            
            System.out.println("1. Hitung gaji per bulan ");
            System.out.println("2. Hitung gaji per tahun ");
            System.out.println("3. Tampilkan total potongan Kesehatan setahun");
            System.out.println("4. Keluar program ");
            System.out.println("Pilih perhitungan yang diinginkan : ");
            pilihan = ns.nextInt();

                switch (pilihan) {
                    case 1:
                        System.out.println("Perhitungan gaji bersih per bulan");
                        System.out.print("Masukkan Gaji Pokok : ");
                        gajiPokok = ns.nextInt();
                        System.out.print("Masukkan Tunjangan Transport : ");
                        tunjanganTransport = ns.nextInt();
                        System.out.print("Masukkan Tunjangan Makan : ");
                        tunjanganMakan = ns.nextInt();

                        potonganKesehatan = gajiPokok * 0.1;
                        gajiPemotongan  = gajiPokok - potonganKesehatan;
                        System.out.println("Gaji pokok dikurangi biaya kesehatan : " + gajiPemotongan);

                        gajiBersihBulanan = gajiPemotongan + tunjanganMakan + tunjanganTransport;
                        System.out.println("Gaji bersih yang diperoleh adalah : " + gajiBersihBulanan);

                        if (gajiBersihBulanan < 5000000 && gajiBersihBulanan > 0) {
                            System.out.println("Pendapatan rendah");
                        } else if (gajiBersihBulanan >= 5000000 && gajiBersihBulanan < 10000000) {
                            System.out.println("Pendapatan sedang");
                        } else {
                            System.out.println("Pendapatan besar");
                        }
                            System.out.println("1. Hitung gaji per tahun ");
                            System.out.println("2. Tampilkan total potongan Kesehatan setahun");
                            System.out.println("3. Keluar program ");
                            System.out.println("Pilih perhitungan yang diinginkan : ");
                            pilihan = ns.nextInt();
                            switch (pilihan) {
                                case 1:
                                    gajiPertahun = gajiBersihBulanan * 12;
                                        System.out.println("Pendapatan pertahun : " + gajiPertahun);
                                        if (gajiPertahun < 5000000 && gajiPertahun > 0) {
                                            System.out.println("Pendapatan rendah");
                                        } else if (gajiPertahun >= 5000000 && gajiPertahun < 10000000) {
                                            System.out.println("Pendapatan sedang");
                                        } else {
                                            System.out.println("Pendapatan besar");
                                        }
                                    break;
                                case 2:
                                    potonganKesehatanPertahun = potonganKesehatan * 12;
                                    System.out.println("Total potongan kesehatan dalam setahun : " + potonganKesehatanPertahun);
                                    break;
                                default:
                                    break;
                            }
                            break;
                    case 2:
                        System.out.println("data belum tersedia");
                            break;
                    case 3:
                        System.out.println("data belum tersedia");
                            break;
                    case 4:
                        break;
                    default:
                        System.out.println("pilihan tidak valid");
                        break;
                }         
                
            ns.nextLine();
            System.out.println("Apakah anda ingin mengulanginya (y/t) : ");
            ulang = ns.nextLine();
        } while (ulang.contentEquals("y")|| ulang.contentEquals("Y"));
        ns.close();
    }
}
