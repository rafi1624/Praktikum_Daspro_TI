public class Kuis_23_Rafi {

    public static void main(String[] args) {
        
        int[] dineIn23 = {6, 10, 9, 12, 5};
        int[] delivery23 = {8, 16, 14, 5, 8};
        int[] takeout23 = {4, 11, 10, 7, 5};
       
        int hargaMakananLuarNegeri23 = 50000,hargaMakananDalamNegeri23 = 35000;
        int biayaTambahanDelivery23 = 10000,biayaTambahanTakeout23 = 5000;
   
        String[] menuMakanan23 = {
            "Italian Food", "Korean Food", "Chinese Food", "Khas Jogja", "Khas Madura"
        };

        System.out.println("===== Total Setiap Menu Makanan Yang Dibeli Pelanggan =====");
        for (int i = 0; i < menuMakanan23.length; i++) {
            System.out.println(menuMakanan23[i] + ": " +
                    (dineIn23[i] + delivery23[i] + takeout23[i]) + " Terjual");
        }

        System.out.println("\n===== Rata-Rata Pembelian Makanan Sesuai Absen =====");
        int menuKhasJogja23 = 3;  
        int totalPembelianMenuKhasJogja23 = dineIn23[menuKhasJogja23] + delivery23[menuKhasJogja23] + takeout23[menuKhasJogja23];
        double rataRataKhasJogja = totalPembelianMenuKhasJogja23 / 3.0;  
        System.out.println("Rata-Rata Pembelian Makanan Khas Jogja (Sisa Bagi = 3) : " + rataRataKhasJogja);

        System.out.println("\n===== Makanan Terlaris Dan Paling Tidak Laku Sesuai Abjad =====");
        System.out.println("Makanan Terlaris Dan Paling Tidak Laku Pada Kategori Dine In (Awalan Abjad A)");             
        int[] kategoriPembelian23 = dineIn23;      
        int maksimumPembelian23 = kategoriPembelian23[0];
        int minimumPembelian23 = kategoriPembelian23[0];
        int terlaris23 = 0;
        int tidakLaku23 = 0;
        
        for (int j = 1; j < kategoriPembelian23.length; j++) {
            if (kategoriPembelian23[j] > maksimumPembelian23) {
                maksimumPembelian23 = kategoriPembelian23[j];
                terlaris23 = j;
                }
                if (kategoriPembelian23[j] < minimumPembelian23) {
                    minimumPembelian23 = kategoriPembelian23[j];
                    tidakLaku23 = j;
                }
            }
                System.out.println("Makanan Terlaris Kategori Dine In : " + menuMakanan23[terlaris23]);
                System.out.println("Makanan Tidak Laku Kategori Dine In : " + menuMakanan23[tidakLaku23]);

        int totalPemasukan23 = 0;
        for (int i = 0; i < dineIn23.length; i++) {
            int harga23 = (i < 3) ? hargaMakananLuarNegeri23 : hargaMakananDalamNegeri23;
            totalPemasukan23 += dineIn23[i] * harga23;
            totalPemasukan23 += delivery23[i] * (harga23 + biayaTambahanDelivery23);
            totalPemasukan23 += takeout23[i] * (harga23 + biayaTambahanTakeout23);
        }

        System.out.println("\nTotal Pemasukan Restoran Dalam Satu Hari : Rp " + totalPemasukan23);
    }
}
