
package PBO9_pertemuan2;

public class OperasiMatematika {
    public static void main(String[] args) {
        
        int x = 22;
        int y = 33;
        int penjumlahan = x + y;
        int pengurangan = x - y;
        int perkalian = x * y;
        double pembagian = (double)x / (double)y;
        
        
        System.out.println("Program Operasi Matematika");
        System.out.println("nilai x = " + x);
        System.out.println("nilai y = " + y);
        System.out.println(x + " + " + y + " = " + penjumlahan);
        System.out.println(x + " - " + y + " = " + pengurangan);
        System.out.println(x + " x " + y + " = " + perkalian);
        System.out.println(x + " / " + y + " = " + (double)pembagian);
        
    }
}
