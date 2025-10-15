
package PBO9_pertemuan2;

public class KelilingSegitiga {
    public static void main(String[] args) {
        
        
//        variabel
        int a = 6;
        int b = 8;
        double hasil = Math.sqrt((a*a) + (b*b));
        double hasilK = (a + b + hasil);
        
        System.out.println("Program Pythagoras");
        System.out.println("Mencari nilai c(miring)");
        System.out.println("Dengan rumus c2=a2+b2");
        System.out.println("nilai a(alas) =" + a);
        System.out.println("nilai b(tinggi) =" + b);
        System.out.println("hasilnya =" + hasil);
        
        System.out.println("Program Keliling segitiga");
        System.out.println("Dengan rumus K = a + b + c");
        System.out.println("nilai a = " + a);
        System.out.println("nilai b = " + b);
        System.out.println("nilai c = " + hasil);
        System.out.println("hasilnya = " + hasilK);
    }
}
