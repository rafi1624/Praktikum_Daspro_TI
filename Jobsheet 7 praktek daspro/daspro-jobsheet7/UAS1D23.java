// Nama : Rafi Abyantara Pratama
// NIM  : 244107020126
// Absen: 23

import java.util.Scanner;

public class UAS1D23 {

    static String[][] dataTim23 = new String[7][4];
    static int jumlahData23 = 0;
    public static void main(String[] args) {
        Scanner sc23 = new Scanner(System.in);
        int pilihan23;

        do {
            System.out.println("=== MENU UTAMA ===");
            System.out.println("1. Input Data Skor Tim");
            System.out.println("2. Tampilkan Tabel Skor");
            System.out.println("3. Tentukan Juara");
            System.out.println("4. Keluar");
            System.out.print("Pilih Menu (1-4): ");
            pilihan23 = sc23.nextInt();

            switch (pilihan23) {
                case 1:
                    inputDataSkorTim23();
                    break;
                case 2:
                    tampilkanTabelSkor23();
                    break;
                case 3:
                    tentukanJuara23();
                    break;
                case 4:
                    System.out.println("Terima Kasih!");
                    break;
                default:
                    System.out.println("Pilihan Tidak Valid.");
                    break;
            }

        } while (pilihan23 != 4);
    }

    public static void inputDataSkorTim23() {
        Scanner sc23 = new Scanner(System.in);
        if (jumlahData23 >= 6) {
            System.out.println("Data Sudah Penuh! Tidak Bisa Menambahkan Data Lagi.");
            return;
        }

        int jumlahTim23 = 6;

        for (int i = 0; i < jumlahTim23; i++) {
            System.out.print("Masukkan Nama Tim ke-" + (i + 1) + " : ");
            String Tim23 = sc23.next();

            System.out.print("Masukkan Skor Level 1: ");
            int level123 = sc23.nextInt();
            if (level123 < 0) {
                System.out.println("Skor tidak valid! Masukkan skor yang tidak negatif.");
                continue;
            }

            System.out.print("Masukkan Skor Level 2: ");
            int level223 = sc23.nextInt();
            if (level223 < 0) {
                System.out.println("Skor tidak valid! Masukkan skor yang tidak negatif.");
                continue;
            }

            int totalSkor23 = level123 + level223;

            if (level123 > 50 && level223 > 50) {
                totalSkor23 += 23;
                
            }
            if (totalSkor23 % 2 == 0) {
                totalSkor23 -= 15;
            }

            dataTim23[jumlahData23][0] = Tim23;
            dataTim23[jumlahData23][1] = String.valueOf(level123);
            dataTim23[jumlahData23][2] = String.valueOf(level223);
            dataTim23[jumlahData23][3] = String.valueOf(totalSkor23);
            jumlahData23++;

            System.out.println("Data Berhasil Ditambahkan!");

            if (jumlahData23 == 6) {
                System.out.println("Maaf Data sudah penuh.");
                break;
            }

        }
    }

    public static void tampilkanTabelSkor23() {
        if (jumlahData23 == 0) {
            System.out.println("Belum Ada Data.");
            return;
        }
    
        System.out.println("-----------------------------------------------------");
        System.out.println("| Nama Tim        | Level 1 | Level 2 | Total Skor  |");
        System.out.println("-----------------------------------------------------");
    
        for (int i = 0; i < jumlahData23; i++) {
            System.out.printf("| %-15s | %-7s | %-7s | %-11s |\n",
                dataTim23[i][0],
                dataTim23[i][1],
                dataTim23[i][2],
                dataTim23[i][3]
            );
        }
    
        System.out.println("-----------------------------------------------------");
    }

    public static void tentukanJuara23() {
        if (jumlahData23 == 0) {
            System.out.println("Belum Ada Data.");
            return;
        }

        int skorTertinggi23 = 0;
        int level2Tertinggi23 = 0;
        String juaraTim23 = "";
        boolean seri23 = false;

        for (int i = 0; i < jumlahData23; i++) {
            int skorSaatIni23 = Integer.parseInt(dataTim23[i][3]);
            int level2SaatIni23 = Integer.parseInt(dataTim23[i][2]);

            if (  level2SaatIni23 > level2Tertinggi23) {
                skorTertinggi23 = skorSaatIni23;
                level2Tertinggi23 = level2SaatIni23;
                juaraTim23 = dataTim23[i][0];
                seri23 = false;
            } else if ( level2SaatIni23 == level2Tertinggi23) {
                seri23 = true;
            }
        }

        if (seri23) {
            System.out.println("Tidak ada pemenang, hasil kompetisi seri. Tim terbaik adalah Rafi");
        } else {
            System.out.println("Selamat Kepada Tim " + juaraTim23 + " Yang Telah Memenangkan Kompetisi dengan Total Skor " + skorTertinggi23 + "!");
        }
    }
}
