import java.util.Scanner;

public class UKLSoal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Jarak (Km)");
        int jarak = input.nextInt();

        System.out.println("Masukkan Berat (Kg)");
        int berat = input.nextInt();

        System.out.println("Masukkan Panjang: ");
        int p = input.nextInt();

        System.out.println("Masukkan lebar: ");
        int l = input.nextInt();

        System.out.println("Masukkan tinggi: ");
        int t = input.nextInt();

        int volume = p*l*t;

        System.out.println("Volume paket = "+volume);

        int biayaperKg;
        if (jarak <= 10){
            biayaperKg = 4250;
        }else{
            biayaperKg = 6000;
        }
        
        int total = biayaperKg*berat;

        if (volume > 100000){
            total += 50000;
        }

        System.out.println("====== BIAYA ======");
        System.out.println("Volume: "+volume+ " Cm");
        System.out.println("Berat: "+berat+" Kg" );
        System.out.println("Jarak pengiriman: "+jarak+" Km");
        System.out.println("Biaya volume: "+(volume > 100000? "Rp 50000 (biaya tambahan)" : "Rp 0"));


        System.out.println("====================");
        System.out.println("Total biaya: Rp "+total);
        System.out.println("Paket anda segera diproses diproses!");

        
    }
    
}
