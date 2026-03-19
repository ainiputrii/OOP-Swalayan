import java.util.Scanner;

public class MainProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataPelanggan basis = new DataPelanggan();
        TransaksiSwalayan transaksi = new TransaksiSwalayan();

        System.out.print("Masukkan nomor pelanggan: ");
        String nomor = sc.nextLine();

        Pelanggan p = basis.cariPelanggan(nomor);
        if (p == null) {
            System.out.println("Nomor pelanggan tidak ditemukan!");
            return;
        }

        int percobaan = 0;
        while (percobaan < 3) {
            System.out.print("Masukkan PIN: ");
            String pin = sc.nextLine();
            if (p.autentifikasi(pin)) {
                break;
            } else {
                percobaan++;
                System.out.println("PIN salah! Percobaan ke-" + percobaan);
            }
        }
        if (percobaan == 3) {
            p.blokir();
            System.out.println("Akun diblokir karena salah PIN sebanyak 3 kali.");
            return;
        }

        String jenis = transaksi.jenisRekening(p.getNomorPelanggan());
        System.out.println("\nSelamat datang, " + p.getNama() + "!");
        System.out.println("Jenis rekening: " + jenis);

        int pilih = -1;

        while (pilih != 0) {
            System.out.println("\n===== MENU TRANSAKSI =====");
            System.out.println("1. Pembelian");
            System.out.println("2. Top Up");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan nominal pembelian: ");
                    double nominalPembelian = sc.nextDouble();
                    transaksi.pembelian(p, nominalPembelian);
                    break;
                case 2:
                    System.out.print("Masukkan nominal top up: ");
                    double nominalTopup = sc.nextDouble();
                    transaksi.topUp(p, nominalTopup);
                    break;
                case 0:
                    System.out.println("Terima kasih! Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak valid!");
                    break;
            }
        }
        sc.close();
    }
}
