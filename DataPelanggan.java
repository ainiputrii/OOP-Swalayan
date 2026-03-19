public class DataPelanggan {
    private Pelanggan[] daftarPelanggan;

    public DataPelanggan() {
        daftarPelanggan = new Pelanggan[] {
        new Pelanggan("3812345678", "Aini", "1234", 1500000),
        new Pelanggan("5611122233", "Naila", "5678", 850000),
        new Pelanggan("7422233344", "Caca", "9999", 2000000)
        };
    }

    public Pelanggan cariPelanggan(String nomor) {
        for (Pelanggan p : daftarPelanggan) {
            if (p.getNomorPelanggan().equals(nomor)) {
            return p;
            }
        }   
    return null;
    }
}
