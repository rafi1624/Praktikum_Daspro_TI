import java.util.Scanner;

public class remidiUAS23 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nim, kelas, nilai;
        String nama;
        String[][] rafi = new String[30][4];
        int jumlahData23 = 0;

        while (jumlahData23 < 30) {
            System.out.println("Masukkan Nama Mahasiswa ke-" + (jumlahData23 + 1) + " : ");
            nama = sc.nextLine();
            System.out.println("Masukkan NIM (angka): ");
            nim = sc.nextInt();
            System.out.println("Masukkan Kelas (angka): ");
            kelas = sc.nextInt();
            System.out.println("Masukkan Nilai (angka): ");
            nilai = sc.nextInt();
            sc.nextLine(); 

            rafi[jumlahData23][0] = nama;
            rafi[jumlahData23][1] = String.valueOf(nim);
            rafi[jumlahData23][2] = String.valueOf(kelas);
            rafi[jumlahData23][3] = String.valueOf(nilai);
            jumlahData23++;

            System.out.println("Apakah Anda ingin menambahkan data lagi? (y/n)");
            String lanjut = sc.nextLine();
            if (lanjut.equalsIgnoreCase("n")) {
                break;
            }
        }

       
        System.out.println("\nDaftar Mahasiswa:");
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-20s %-10s %-10s %-10s\n", "Nama", "NIM", "Kelas", "Nilai");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < jumlahData23; i++) {
            System.out.printf("%-20s %-10s %-10s %-10s\n",
                rafi[i][0],
                rafi[i][1],
                rafi[i][2],
                rafi[i][3]
            );
        }
    }
}
