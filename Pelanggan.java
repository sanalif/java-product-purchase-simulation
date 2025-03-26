class Pelanggan {
    private String idPelanggan;
    private String nama;
    private String email;
    private double saldo;

    public Pelanggan(String idPelanggan, String nama, String email, double saldo) {
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.email = email;
        this.saldo = saldo;
    }

    public void tampilkanInfoPelanggan() {
        System.out.println("ID: " + idPelanggan + " | Nama: " + nama + " | Email: " + email + " | Saldo: Rp " + saldo);
    }

    public void topUpSaldo(double jumlah) {
        saldo += jumlah;
    }

    public boolean kurangiSaldo(double jumlah) {
        if (saldo >= jumlah) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }

    public double getSaldo() {
        return saldo;
    }
    
    public String getNama() {
        return nama;
    }
}