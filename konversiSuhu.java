
package PBO9_pertemuan2;

public class konversiSuhu {
    public static void main(String[] args) {
        
        double c = 10;
        double f = 15;
        double r = 5;
        double a1 = (9.0/5.0) * c + 32;
        double a2 = (5.0/9.0) * (f - 32);
        double b1 = (4.0/5.0) * c;
        double b2 = (5.0/4.0) * r;
        double c1 = (4.0/9.0) * (f - 32);
        double c2 = (9.0/4.0) * r + 32;
        
        System.out.println("Program Konversi Suhu");
        System.out.println("Nilai c = " + c);
        System.out.println("Nilai f = " + f);
        System.out.println("Nilai r = " + r);
        System.out.println("a. Celcius ke Fahrenheit dan sebaliknya");
        System.out.println("b. Celcius ke Reamur dan sebaliknya");
        System.out.println("c. Fahrenheit ke Reamur dan sebaliknya");
        System.out.println("jawaban");
        System.out.println("a.1 = " + a1);
        System.out.println("a.2 = " + a2);
        System.out.println("b.1 = " + b1);
        System.out.println("b.2 = " + b2);
        System.out.println("c.1 = " + c1);
        System.out.println("c.2 = " + c2);
    }
 
}
