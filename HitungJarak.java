
package PBO9_pertemuan2;

public class HitungJarak {
    public static void main(String[] args) {
        
        
        double bubu = 384400;
        double buma = 152100000;
        double keccahy = 3e8;
        double totkm = bubu + buma;
        double totmeter = totkm * 1000;
        double waktudetik = totmeter / keccahy;
        double waktumenit = waktudetik / 60;
        
        System.out.println("Program Menghitung jarak");
        System.out.println("Jarak bumi ke bulan " + bubu + "km");
        System.out.println("Jarak bumi ke matahari " + buma + "juta km");
        System.out.println("Maka berapa jarak bumi ke bulan dan matahari?");
        System.out.println("Jawaban ");
        System.out.println("Total jarak = " + totkm);
        System.out.println("Waktu tempuh cahaya: " + waktudetik + " detik");
        System.out.println("Atau sekitar: " + waktumenit + " menit");
        
    }
    
}
