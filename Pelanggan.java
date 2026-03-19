public class Pelanggan {
    private final String noPel;
    private final String nama;
    private final String pin;
    private double saldo;
    private boolean diblokir = false;

    public Pelanggan(String noPel, String nama, String pin, double saldo) {
        this.noPel = noPel;
        this.nama = nama;
        this.pin = pin;
        this.saldo = saldo;
    }

    public boolean autentifikasi(String inputPin) {
        return inputPin.equals(pin);
    }

    public void blokir() {
        diblokir = true;
    }

    public boolean akunDiblokir() {
        return diblokir;
    }

    public String getNomorPelanggan() {
        return noPel;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNama() {
        return nama;
    }
}