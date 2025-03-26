class Transaksi {
    private String idTransaksi;
    private Pelanggan pelanggan;
    private Produk produk;
    private int jumlahBeli;
    private double totalHarga;

    public Transaksi(String idTransaksi, Pelanggan pelanggan, Produk produk, int jumlahBeli) {
        this.idTransaksi = idTransaksi;
        this.pelanggan = pelanggan;
        this.produk = produk;
        this.jumlahBeli = jumlahBeli;
        this.totalHarga = produk.getHarga() * jumlahBeli;
    }

    public void prosesTransaksi() {
        if (pelanggan.getSaldo() >= totalHarga && produk.kurangiStok(jumlahBeli)) {
            pelanggan.kurangiSaldo(totalHarga);
            System.out.println("Transaksi Berhasil! Berikut detail transaksi:");
            tampilkanDetailTransaksi();
        } else {
            System.out.println("Transaksi Gagal! Saldo tidak mencukupi atau stok tidak tersedia.");
        }
    }

    public void tampilkanDetailTransaksi() {
        System.out.println("ID Transaksi: " + idTransaksi + 
                " | Pelanggan: " + pelanggan.getNama() + 
                " | Produk: " + produk.getNamaProduk() + 
                " | Jumlah: " + jumlahBeli + 
                " | Total Harga: Rp " + totalHarga +"\n");
    }
}