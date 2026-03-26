import java.util.Scanner;

public class tes {
    static String[][] dataKRS = new String[100][5];  // Array untuk menyimpan data KRS
    static int jumlahData = 0;  // Variabel untuk menghitung jumlah data mahasiswa yang dimasukkan

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        // Loop utama untuk menampilkan menu
        do {
            System.out.println("\n=== Menu Sistem KRS ===");
            System.out.println("1. Tambah Data KRS");
            System.out.println("2. Tampilkan Daftar KRS Berdasarkan NIM");
            System.out.println("3. Analisis Mahasiswa dengan SKS < 20");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1:
                    tambahDataKRS(scanner);  // Menambah data KRS mahasiswa
                    break;
                case 2:
                    tampilkanDataKRS(scanner);  // Menampilkan KRS berdasarkan NIM
                    break;
                case 3:
                    analisisSKS();  // Menganalisis mahasiswa dengan SKS kurang dari 20
                    break;
                case 4:
                    System.out.println("Terimakasih! Program selesai.");  // Keluar dari program
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih menu yang benar.");
            }
        } while (pilihan != 4);  // Program akan terus berjalan sampai memilih menu 4 untuk keluar

        scanner.close();
    }

    // Fungsi untuk menambah data KRS mahasiswa
    public static void tambahDataKRS(Scanner scanner) {
        System.out.print("Masukkan NIM Mahasiswa: ");
        scanner.nextLine();  // Menghapus newline dari input sebelumnya
        String nim = scanner.nextLine();
        System.out.print("Masukkan Nama Mahasiswa: ");
        String nama = scanner.nextLine();

        int totalSKS = 0;
        // Loop untuk memasukkan mata kuliah
        while (true) {
            System.out.print("Masukkan Kode Mata Kuliah: ");
            String kodeMatkul = scanner.nextLine();
            System.out.print("Masukkan Nama Mata Kuliah: ");
            String namaMatkul = scanner.nextLine();
            System.out.print("Masukkan Jumlah SKS (1-3): ");
            int sks = scanner.nextInt();
            scanner.nextLine();  // Menghapus newline setelah input

            // Validasi input SKS
            if (sks < 1 || sks > 3) {
                System.out.println("SKS harus antara 1 dan 3. Coba lagi.");
                continue;
            }

            // Validasi total SKS agar tidak lebih dari 24
            if (totalSKS + sks > 24) {
                System.out.println("Total SKS tidak boleh lebih dari 24.");
                break;  // Keluar dari loop jika total SKS melebihi batas
            }

            // Menyimpan data mata kuliah ke dalam array
            dataKRS[jumlahData][0] = nim;
            dataKRS[jumlahData][1] = nama;
            dataKRS[jumlahData][2] = kodeMatkul;
            dataKRS[jumlahData][3] = namaMatkul;
            dataKRS[jumlahData][4] = String.valueOf(sks);
            jumlahData++;

            totalSKS += sks;  // Menambah SKS ke total

            // Tanya apakah ingin menambah mata kuliah lagi
            System.out.print("Tambah mata kuliah lagi? (y/n): ");
            String lagi = scanner.nextLine();
            if (!lagi.equalsIgnoreCase("y")) {
                break;  // Keluar jika tidak ingin menambah mata kuliah lagi
            }
        }
    }

    // Fungsi untuk menampilkan daftar KRS berdasarkan NIM
    public static void tampilkanDataKRS(Scanner scanner) {
        System.out.print("Masukkan NIM Mahasiswa untuk melihat daftar KRS: ");
        scanner.nextLine();  // Menghapus newline setelah input
        String nim = scanner.nextLine();

        boolean ditemukan = false;
        int totalSKS = 0;

        // Mencari dan menampilkan data KRS mahasiswa
        System.out.println("\nDaftar KRS Mahasiswa:");
        for (int i = 0; i < jumlahData; i++) {
            if (dataKRS[i][0].equals(nim)) {  // Jika NIM ditemukan
                if (!ditemukan) {  // Tampilkan nama dan NIM hanya sekali
                    System.out.println("Nama: " + dataKRS[i][1]);
                    System.out.println("NIM: " + dataKRS[i][0]);
                    System.out.println("Mata Kuliah yang Diambil:");
                    ditemukan = true;
                }
                System.out.println("- " + dataKRS[i][2] + " | " + dataKRS[i][3] + " | SKS: " + dataKRS[i][4]);
                totalSKS += Integer.parseInt(dataKRS[i][4]);  // Menambahkan SKS
            }
        }

        // Jika data ditemukan, tampilkan total SKS
        if (ditemukan) {
            System.out.println("Total SKS: " + totalSKS);
        } else {
            System.out.println("Data KRS dengan NIM tersebut tidak ditemukan.");
        }
    }

    // Fungsi untuk menganalisis mahasiswa dengan SKS kurang dari 20
    public static void analisisSKS() {
        int count = 0;
        boolean[] mahasiswaDihitung = new boolean[jumlahData];  // Menandai mahasiswa yang sudah dihitung

        // Menghitung total SKS setiap mahasiswa
        for (int i = 0; i < jumlahData; i++) {
            String nim = dataKRS[i][0];

            // Lewati jika mahasiswa sudah dihitung
            if (mahasiswaDihitung[i]) {
                continue;
            }

            int totalSKS = 0;

            // Loop untuk menghitung total SKS mahasiswa yang sama
            for (int j = 0; j < jumlahData; j++) {
                if (dataKRS[j][0].equals(nim)) {
                    totalSKS += Integer.parseInt(dataKRS[j][4]);  // Menambahkan SKS
                    mahasiswaDihitung[j] = true;  // Tandai mahasiswa ini sudah dihitung
                }
            }

            // Jika total SKS kurang dari 20, hitung
            if (totalSKS < 20) {
                count++;
            }
        }

        System.out.println("Jumlah mahasiswa dengan total SKS kurang dari 20: " + count);
    }
}
