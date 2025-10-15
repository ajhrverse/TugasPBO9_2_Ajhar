
package PBO9_pertemuan2;


public class Increment {
    public static void main(String[] args) {
        
        int a = 5;
        
        System.out.println("Program Increment");
        System.out.println("Sebelum Increment : " + a);
        System.out.println("Sesudah Increment Prefix : " + a++);
        System.out.println("kenapa tidak bertambah karena nilainya diisi dulu belum ditambahkan");
        System.out.println("Sesudah Increment Postfix : " + ++a);
        System.out.println("kenpa hasilnya 7 karena nilai tadi sudah ditambahkan dan ditambhkan kembali");
        
    }
    
}
