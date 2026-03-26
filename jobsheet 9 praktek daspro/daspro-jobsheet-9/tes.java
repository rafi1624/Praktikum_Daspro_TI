import java.util.Scanner;

public class tes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan banyak data: ");
        int banyakData = sc.nextInt();
        
        int[] luasTanah = new int[banyakData];
        for (int i = 0; i < banyakData; i++) {
            System.out.print("Masukkan luas tanah ke-" + (i + 1) + ": ");
            luasTanah[i] = sc.nextInt();
        }

        System.out.print("Tentukan luas tanah minimum: ");
        int minimum = sc.nextInt();
        
        
        int terkecil = Integer.MAX_VALUE;
        boolean ditemukan = false;
        
        for (int luas : luasTanah) {
            if (luas >= minimum && luas < terkecil) {
                terkecil = luas;
                ditemukan = true;
            }
        }
        
        if (ditemukan) {
            System.out.println("Luas tanah terkecil yang dapat dipilih adalah " + terkecil + ".");
        } else {
            System.out.println("Tuan Leo tidak dapat membangun rumah.");
        }

       
    }
}
