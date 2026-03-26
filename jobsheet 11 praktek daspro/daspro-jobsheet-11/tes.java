import java.util.Scanner;

public class tes {

    static int[][] penjualan = {
        {20, 20, 25, 20, 10, 60, 10},  
        {30, 80, 40, 10, 15, 20, 25}, 
        {5, 9, 20, 25, 10, 5, 45},    
        {50, 8, 17, 18, 10, 30, 6},   
        {15, 10, 16, 15, 10, 10, 55}  
    };

    static String[] menu = {"Kopi", "Teh", "Es Degan", "Roti Bakar", "Gorengan"};

    // Menampilkan Data Penjualan
    public static void tampilkanData() {
        System.out.println("\nData Penjualan:");
        System.out.println("Menu  Hari 1  Hari 2  Hari 3  Hari 4  Hari 5  Hari 6  Hari 7");
        for (int i = 0; i < menu.length; i++) {
            System.out.print(menu[i] + "   ");
            for (int j = 0; j < penjualan[i].length; j++) {
                System.out.print(penjualan[i][j] + "       ");
            }
            System.out.println();
        }
    }

    // Menginputkan Data Penjualan
    public static void inputData() {
        Scanner input = new Scanner(System.in);
        System.out.println("\nInput Data Penjualan:");
        for (int i = 0; i < menu.length; i++) {
            for (int j = 0; j < penjualan[i].length; j++) {
                System.out.print("Masukkan penjualan untuk " + menu[i] + " di hari ke-" + (j + 1) + ": ");
                penjualan[i][j] = input.nextInt();
            }
        }
        System.out.println("Data penjualan berhasil diperbarui.");
    }

    // Menampilkan Menu dengan Penjualan Tertinggi
    public static void menuTertinggi() {
        int maxPenjualan = 0;
        String menuTertinggi = "";
        for (int i = 0; i < menu.length; i++) {
            int totalPenjualan = 0;
            for (int j = 0; j < penjualan[i].length; j++) {
                totalPenjualan += penjualan[i][j];
            }
            if (totalPenjualan > maxPenjualan) {
                maxPenjualan = totalPenjualan;
                menuTertinggi = menu[i];
            }
        }
        System.out.println("\nMenu dengan penjualan tertinggi adalah " + menuTertinggi + " dengan total " + maxPenjualan + ".");
    }

    // Menghitung Rata-rata Penjualan
    public static void rataRata() {
        System.out.println("\nRata-rata Penjualan Per Menu:");
        for (int i = 0; i < menu.length; i++) {
            int totalPenjualan = 0;
            for (int j = 0; j < penjualan[i].length; j++) {
                totalPenjualan += penjualan[i][j];
            }
            double rataRata = (double) totalPenjualan / penjualan[i].length;
            System.out.println(menu[i] + ": " + rataRata);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Menu Program ===");
            System.out.println("1. Tampilkan Data Penjualan");
            System.out.println("2. Input Data Penjualan");
            System.out.println("3. Menu dengan Penjualan Tertinggi");
            System.out.println("4. Rata-rata Penjualan Setiap Menu");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1:
                    tampilkanData();
                    break;
                case 2:
                    inputData();
                    break;
                case 3:
                    menuTertinggi();
                    break;
                case 4:
                    rataRata();
                    break;
                case 5:
                    running = false;
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }
}
