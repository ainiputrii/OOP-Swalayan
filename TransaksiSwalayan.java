public class TransaksiSwalayan {
    public String jenisRekening(String nomorPelanggan) {
        String prefix = nomorPelanggan.substring(0, 2);

        switch (prefix) {
            case "38": return "silver";
            case "56": return "gold";
            case "74": return "platinum";
            default: return "tidak diketahui";
        }
    }

    public double hitungCashback(String jenis, double jumlah) {
        if (jumlah > 1_000_000) {
            switch (jenis) {
                case "silver": return jumlah * 0.05;
                case "gold": return jumlah * 0.07;
                case "platinum": return jumlah * 0.10;
            }
        } else {
            switch (jenis) {
            case "gold": return jumlah * 0.02;
            case "platinum": return jumlah * 0.05;
            }
        }
        return 0;
    }

    public void pembelian(Pelanggan p, double jumlah) {
        if (p.akunDiblokir()) {
            System.out.println("Akun diblokir! Tidak bisa melakukan transaksi.");
            return;
        }
            
        String jenis = jenisRekening(p.getNomorPelanggan());
        double cashback = hitungCashback(jenis, jumlah);
        double saldo = p.getSaldo();

        if (saldo - jumlah + cashback < 10000) {
            System.out.println("Transaksi gagal! Saldo harus minimal Rp 10.000 setelah transaksi.");
            return;
        }

        p.setSaldo(saldo - jumlah + cashback);

        System.out.println("Pembelian berhasil!");
        System.out.println("Cashback diterima: Rp " + cashback);
        System.out.println("Saldo akhir: Rp " + p.getSaldo());
    }

    public void topUp(Pelanggan p, double jumlah) {
        if (p.akunDiblokir()) {
            System.out.println("Akun diblokir! Tidak dapat melakukan top up.");
            return;
        }

        p.setSaldo(p.getSaldo() + jumlah);
        System.out.println("Top up berhasil!");
        System.out.println("Saldo sekarang: Rp " + p.getSaldo());
    }
}
