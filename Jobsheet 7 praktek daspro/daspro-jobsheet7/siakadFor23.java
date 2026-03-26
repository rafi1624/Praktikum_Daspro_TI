import java.util.Scanner;

public class siakadFor23 {

    static String[][] dataTim23 = new String[7][4];
    static int jumlahData23 = 0;
    public static void main(String[] args) {
        Scanner sc23 = new Scanner(System.in);
        int pilihan23;
        
         do {
            System.out.println("=== MENU UTAMA ===");
            System.out.println("1. Input Data Skor Tim");
            System.out.println("2. Tampilkasn Tabel Skor");
            System.out.println("3. Tentukan Juara");
            System.out.println("4. Keluar");
            System.out.println("Pilih Menu (1-4) : ");
            pilihan23 = sc23.nextInt();

            switch (pilihan23) {
                case 1:
                    inputDataSkorTim23(sc23);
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
            
         } while (pilihan23 !=4);
    }
    public static void inputDataSkorTim23(Scanner sc23){
        if (jumlahData23 >= 6) {
            System.out.println("Data sudah penuh!");
            return;
        }

        System.out.print("Masukkan Nama Tim: ");
        String Tim23 = sc23.next();
        System.out.print("Masukkan Skor Level 1: ");
        int level123 = sc23.nextInt();
        System.out.print("Masukkan Skor Level 2: ");
        int level223 = sc23.nextInt();

        int totalSkor23 = level123 + level223;

        dataTim23[jumlahData23][0] = Tim23;
        dataTim23[jumlahData23][1] = String.valueOf(level123);
        dataTim23[jumlahData23][2] = String.valueOf(level223);
        dataTim23[jumlahData23][3] = String.valueOf(totalSkor23);
        jumlahData23++;
    }    
    public static void tampilkanTabelSkor23(){
        if (jumlahData23 == 0) {
            System.out.println("Belum ada data.");
            return;
        }
        System.out.println("Tabel Skor Turnamen");
        for (int i = 0; i < jumlahData23; i++){
            System.out.println("Nama Tim " + dataTim23[i][0] + " | Skor Level 1 " + dataTim23[i][1] + " | Skor Level 2 " + dataTim23[i][2]  + " | Total Skor " + dataTim23[i][3] + " | ");
        }
    }
    public static void tentukanJuara23(){
        if (jumlahData23 == 0) {
            System.out.println("Belum ada data.");
            return;
        }
        int skorTertinggi23 = 0;
        String juaraTim23 = "";
        for (int i = 0; i < jumlahData23; i++){
            int skorSaatIni23 = Integer.parseInt(dataTim23[i][3]);
            if (skorSaatIni23 > skorTertinggi23) {
                skorTertinggi23 = skorSaatIni23;
                juaraTim23 = dataTim23[i][0];
            }
        }
        System.out.println("Selamat Kepada Tim " + juaraTim23 + " Yang Telah Memenangkan Kompetisi dengan Total Skor " + skorTertinggi23 + "!");
    }
}
