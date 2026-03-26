import java.util.Scanner;

public class Siakad23 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = sc.nextInt();
        
        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlahMataKuliah = sc.nextInt();

        
        int[][] nilai = new int[jumlahSiswa][jumlahMataKuliah];
        
       
        for (int i = 0; i < jumlahSiswa; i++) {
            System.out.println("Input Nilai Mahasiswa Ke-" + (i + 1));
            double totalPerSiswa = 0;
            
            for (int j = 0; j < jumlahMataKuliah; j++) {
                System.out.print("Nilai Mata Kuliah " + (j + 1) + " : ");
                nilai[i][j] = sc.nextInt();
                totalPerSiswa += nilai[i][j];
            }

            System.out.println("Nilai Rata-Rata Mahasiswa " + (i + 1) + ": " + totalPerSiswa / jumlahMataKuliah);
        }

        System.out.println("\n====================================");
        System.out.println("Rata-Rata Nilai Setiap Mata Kuliah: ");
        for (int j = 0; j < jumlahMataKuliah; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < jumlahSiswa; i++) {
                totalPerMatkul += nilai[i][j];
            }

            System.out.println("Mata Kuliah " + (j + 1) + ": " + totalPerMatkul / jumlahSiswa);
        }

    }
}

import java.text.DecimalFormat;

public class Restoran {  // Hanya public di kelas utama

    // Data tabel pembelian makanan
    String[] menuMakanan = {
        "Italian food", "Korean food", "Chinese food", "Khas Jogja", "Khas Madura"
    };

    // Data pembelian per menu makanan untuk jenis layanan Dine In, Delivery, dan Takeout
    int[] dineIn = {6, 10, 9, 12, 5};
    int[] delivery = {8, 16, 14, 5, 8};
    int[] takeout = {4, 11, 10, 7, 5};

    // Harga untuk makanan luar negeri dan dalam negeri
    int hargaMakananAsing = 50000; // harga menu luar negeri (Italian, Korean, Chinese)
    int hargaMakananDalamNegeri = 35000; // harga menu dalam negeri (Khas Jogja, Khas Madura)

    // Biaya tambahan untuk Delivery dan Takeout
    int biayaDelivery = 10000;
    int biayaTakeout = 5000;

    // Fungsi untuk menentukan harga makanan berdasarkan kategori (luar negeri atau dalam negeri)
    int hargaMakanan(int menuIndex) {
        if (menuIndex < 3) {  // Menu luar negeri: Italian, Korean, Chinese
            return hargaMakananAsing;  // Harga makanan luar negeri Rp 50.000
        } else {  // Menu dalam negeri: Khas Jogja, Khas Madura
            return hargaMakananDalamNegeri;  // Harga makanan dalam negeri Rp 35.000
        }
    }

    // Fungsi untuk menghitung total pemasukan berdasarkan pembelian
    int hitungPemasukan() {
        int totalPemasukan = 0;
        for (int i = 0; i < menuMakanan.length; i++) {
            int harga = hargaMakanan(i);

            // Total pembelian untuk setiap jenis layanan (Dine In, Delivery, Takeout)
            totalPemasukan += dineIn[i] * harga;
            totalPemasukan += delivery[i] * (harga + biayaDelivery);
            totalPemasukan += takeout[i] * (harga + biayaTakeout);
        }
        return totalPemasukan;
    }

    // Fungsi untuk menentukan menu makanan yang paling laku dan paling tidak laku
    String[] makananTerlarisDanTidakLaku() {
        int[] totalPembelian = new int[menuMakanan.length];
        for (int i = 0; i < menuMakanan.length; i++) {
            totalPembelian[i] = dineIn[i] + delivery[i] + takeout[i];
        }

        int terlarisIndex = 0;
        int tidakLakuIndex = 0;

        for (int i = 1; i < menuMakanan.length; i++) {
            if (totalPembelian[i] > totalPembelian[terlarisIndex]) {
                terlarisIndex = i;
            }
            if (totalPembelian[i] < totalPembelian[tidakLakuIndex]) {
                tidakLakuIndex = i;
            }
        }

        return new String[]{menuMakanan[terlarisIndex], menuMakanan[tidakLakuIndex]};
    }

    // Fungsi untuk menghitung rata-rata pembelian berdasarkan nomor absen
    double rataRataBerdasarkanAbsen(int absen) {
        int menuIndex = absen % 5;
        int[] pembelianMenu = {dineIn[menuIndex], delivery[menuIndex], takeout[menuIndex]};
        double rataRata = (double) (pembelianMenu[0] + pembelianMenu[1] + pembelianMenu[2]) / 3;
        return rataRata;
    }

    // Fungsi untuk menentukan jenis layanan berdasarkan nama depan
    String jenisLayanan(String namaDepan) {
        if ("ADGJMPTW".indexOf(namaDepan) != -1) {
            return "Dine In";
        } else if ("BEHKNRUYZ".indexOf(namaDepan) != -1) {
            return "Delivery";
        } else {
            return "Takeout";
        }
    }

    void tampilkanInformasi(int absen, String namaDepan) {
        // Hitung total pemasukan restoran dalam satu hari
        int totalPemasukan = hitungPemasukan();

        // Banyaknya setiap menu makanan yang dibeli pelanggan untuk semua jenis layanan
        System.out.println("Banyaknya pembelian per menu makanan untuk semua jenis layanan:");
        for (int i = 0; i < menuMakanan.length; i++) {
            System.out.println(menuMakanan[i] + ": Dine In = " + dineIn[i] +
                    ", Delivery = " + delivery[i] + ", Takeout = " + takeout[i]);
        }

        // Rata-rata pembelian makanan berdasarkan absen
        double rataRata = rataRataBerdasarkanAbsen(absen);
        System.out.println("\nRata-rata pembelian untuk absen " + absen + ": " + rataRata);

        // Makanan terlaris dan paling tidak laku
        String[] makanan = makananTerlarisDanTidakLaku();
        System.out.println("\nMakanan terlaris: " + makanan[0]);
        System.out.println("Makanan paling tidak laku: " + makanan[1]);

        // Jenis layanan berdasarkan huruf pertama nama depan
        String layanan = jenisLayanan(namaDepan);
        System.out.println("\nJenis layanan yang digunakan: " + layanan);

        // Total pemasukan restoran dalam satu hari
        System.out.println("\nTotal pemasukan restoran dalam satu hari: Rp " + totalPemasukan);
    }

    public static void main(String[] args) {
        // Membuat objek Restoran
        Restoran restoran = new Restoran();

        // Masukkan absen dan nama depan
        int absen = 23; // berdasarkan soal
        String namaDepan = "A"; // berdasarkan soal

        // Tampilkan informasi
        restoran.tampilkanInformasi(absen, namaDepan);
    }
}
