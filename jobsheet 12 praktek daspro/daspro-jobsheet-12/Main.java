import java.util.Scanner;

public class Main {
    static String[][] dataKRS = new String[24][5];
    static int jumlahData = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== Sistem Pengisian KRS ===");
            System.out.println("1. Tambah Data KRS");
            System.out.println("2. Tampilkan Daftar KRS Berdasarkan NIM");
            System.out.println("3. Analisis Mahasiswa dengan SKS < 20");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1:
                    tambahKRS(scanner);
                    break;
                case 2:
                    tampilkanKRS(scanner);
                    break;
                case 3:
                    analisisSKS();
                    break;
                case 4:
                    System.out.println("Keluar dari program.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 4);

        scanner.close();
    }

    public static void tambahKRS(Scanner scanner) {
        System.out.print("Masukkan NIM Mahasiswa: ");
        scanner.nextLine();
        String nim = scanner.nextLine();
        System.out.print("Masukkan Nama Mahasiswa: ");
        String nama = scanner.nextLine();

        int totalSKS = 0;
        while (true) {
            System.out.print("Masukkan Kode Mata Kuliah: ");
            String kodeMatkul = scanner.nextLine();
            System.out.print("Masukkan Nama Mata Kuliah: ");
            String namaMatkul = scanner.nextLine();
            System.out.print("Masukkan Jumlah SKS (1-3): ");
            int sks = scanner.nextInt();
            scanner.nextLine();

            if (sks < 1 || sks > 3) {
                System.out.println("Jumlah SKS tidak valid. Harus antara 1 dan 3.");
                continue;
            }

            if (totalSKS + sks > 24) {
                System.out.println("Total SKS tidak boleh lebih dari 24.");
                break;
            }

            dataKRS[jumlahData][0] = nim;
            dataKRS[jumlahData][1] = nama;
            dataKRS[jumlahData][2] = kodeMatkul;
            dataKRS[jumlahData][3] = namaMatkul;
            dataKRS[jumlahData][4] = String.valueOf(sks);
            jumlahData++;

            totalSKS += sks;
            System.out.print("Tambah mata kuliah lagi? (y/n): ");
            String lagi = scanner.nextLine();
            if (!lagi.equalsIgnoreCase("y")) break;
        }
    }

    public static void tampilkanKRS(Scanner scanner) {
        System.out.print("Masukkan NIM Mahasiswa: ");
        scanner.nextLine();
        String nim = scanner.nextLine();

        boolean ditemukan = false;
        int totalSKS = 0;

        System.out.println("\nDaftar KRS Mahasiswa:");
        for (int i = 0; i < jumlahData; i++) {
            if (dataKRS[i][0].equals(nim)) {
                ditemukan = true;
                if (totalSKS == 0) {
                    System.out.println("Nama: " + dataKRS[i][1]);
                    System.out.println("NIM: " + dataKRS[i][0]);
                    System.out.println("Mata Kuliah:");
                }
                System.out.println("- " + dataKRS[i][2] + " | " + dataKRS[i][3] + " | SKS: " + dataKRS[i][4]);
                totalSKS += Integer.parseInt(dataKRS[i][4]);
            }
        }

        if (ditemukan) {
            System.out.println("Total SKS: " + totalSKS);
        } else {
            System.out.println("Data KRS dengan NIM tersebut tidak ditemukan.");
        }
    }
    public static void analisisSKS() {
        int count = 0;
        boolean[] mahasiswaDihitung = new boolean[jumlahData]; 
        for (int i = 0; i < jumlahData; i++) {
            String nim = dataKRS[i][0];
    
            if (mahasiswaDihitung[i]) {
                continue; 
            }
    
            int totalSKS = 0;
    
           
            for (int j = 0; j < jumlahData; j++) {
                if (dataKRS[j][0].equals(nim)) {
                    totalSKS += Integer.parseInt(dataKRS[j][4]);
                    mahasiswaDihitung[j] = true; 
                }
            }
    
           
            if (totalSKS < 20) {
                count++;
            }
        }
    
        System.out.println("Jumlah mahasiswa dengan total SKS kurang dari 20: " + count);
    }
}