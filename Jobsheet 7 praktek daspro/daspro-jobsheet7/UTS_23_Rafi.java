import java.util.Scanner;

public class UTS_23_Rafi {
    public static void main(String[] args) {
        Scanner scanner23 = new Scanner(System.in);
        String jenisBahanBakar23;
        int jumlahLiter23;
        String nomorKendaraan23;
        double totalPendapatan23 = 0;
        int totalKendaraan23 = 0;

        while (true) {
            System.out.print("Masukkan jenis bahan bakar (Pertalite/Pertamax) atau 'selesai' untuk keluar: ");
            jenisBahanBakar23 = scanner23.nextLine();

            if (jenisBahanBakar23.equalsIgnoreCase("selesai")) {
                break;
            }

            if (!jenisBahanBakar23.equalsIgnoreCase("Pertalite") && !jenisBahanBakar23.equalsIgnoreCase("Pertamax")) {
                System.out.println("Jenis bahan bakar tidak valid. Silakan coba lagi.");
                continue;
            }

            System.out.print("Masukkan jumlah liter: ");
            jumlahLiter23 = scanner23.nextInt();
            scanner23.nextLine(); 

            if (jumlahLiter23 <= 0) {
                System.out.println("Jumlah liter tidak valid. Silakan coba lagi.");
                continue;
            }

            System.out.print("Masukkan nomor kendaraan: ");
            nomorKendaraan23 = scanner23.nextLine();

            double hargaPerLiter23 = jenisBahanBakar23.equalsIgnoreCase("Pertalite") ? 10000 : 14000;
            double totalBiaya23 = hargaPerLiter23 * jumlahLiter23;
            double diskon23 = 0;

            
            if (nomorKendaraan23.startsWith("1")) {
                diskon23 += 0.02 * totalBiaya23;
            }

            
            if (jenisBahanBakar23.equalsIgnoreCase("Pertamax") && jumlahLiter23 > 10) {
                diskon23 += 0.05 * totalBiaya23;
            }

            if (jenisBahanBakar23.equalsIgnoreCase("Pertamax") && jumlahLiter23 > 10 && nomorKendaraan23.charAt(3) == 1) {
                diskon23 = 0.07 * totalBiaya23;
            }
            
            totalBiaya23 -= diskon23;
            totalPendapatan23 += totalBiaya23;
            totalKendaraan23++;

            System.out.printf("Total biaya setelah diskon: Rp %.2f%n", totalBiaya23);
        }

        System.out.printf("Total kendaraan: %d%n", totalKendaraan23);
        System.out.printf("Total pendapatan: Rp %.2f%n", totalPendapatan23);
       
    }
}