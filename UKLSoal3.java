import java.util.Scanner;

public class UKLSoal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Masukkan Jumlah Siswa: ");
        int jmlsiswa = input.nextInt();
        int temp = 0;
        for (int i = 1; i <= jmlsiswa; i++ ){
            System.out.println("Masukkan Nilai Siswa: "+i);
            int nilai = input.nextInt();
            temp +=nilai;
        }
        System.out.println("Rata rata Nilai Siswa adalah: "+temp/jmlsiswa);
    }
    
}
