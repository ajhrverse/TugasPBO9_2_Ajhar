
package PBO9_pertemuan2;

public class ChangeString {
    public static void main(String[] args) {
        
        String huruf = "Saya Belajar Java";
        String kecil = huruf.toLowerCase();
        String kapital = huruf.toUpperCase();
        
        
        System.out.println("Program Mengubah String");
        System.out.println("Saya Belajar Java");
        System.out.println("menjadi :");
        System.out.println("a. huruf kecil semua");
        System.out.println("b. HURUF KAPITAL SEMUA");
        System.out.println("Jawaban ");
        System.out.println("a. " + kecil);
        System.out.println("b. " + kapital);
    }
}
