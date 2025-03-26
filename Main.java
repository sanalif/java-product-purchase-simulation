public class Main {
    public static void main(String[] args) {
        Produk produk1 = new Produk("P123", "Laptop", 7500000, 10);
        Pelanggan pelanggan1 = new Pelanggan("C001", "Budi", "budi@gmail.com", 10000000);

        System.out.println("\nInformasi Produk: ");
        produk1.tampilkanInfoProduk();
        
        System.out.println("\nInformasi Pelanggan: ");
        pelanggan1.tampilkanInfoPelanggan();

        System.out.println("\nProses Transaksi: ");
        Transaksi transaksi1 = new Transaksi("T001", pelanggan1, produk1, 1);
        transaksi1.prosesTransaksi();
    }
}