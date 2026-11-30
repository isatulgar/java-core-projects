import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

 public class VAT_calculation{

    public static void main(String[] args) {
        /* KDV Oranı = %18
        KDV'siz Fiyat = 10
        KDV'li fiyat 11.8;
        KDV tutarı = 1.8;
        1000 TL Yukarı ise KDV Oranı = %8 */

    System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

    double tutar, kdvliTutar, toplamTutar;

    Scanner input = new Scanner(System.in);

    System.out.print("Tutar Giriniz:  ");
    tutar = input.nextDouble();

 if (tutar <= 0) {
    System.out.println("Geçersiz Değer Girişi Yaptınız!");
} else if (tutar < 1000) {
    kdvliTutar = tutar * 0.18;
    toplamTutar = tutar + kdvliTutar;
    System.out.println("KDV'li Toplam Tutar: " + toplamTutar + "TL");
    System.out.println("KDV Tutarı: " + kdvliTutar + "TL");
} else {
    kdvliTutar = tutar * 0.08;
    toplamTutar = tutar + kdvliTutar;
    System.out.println("KDV'li Toplam Tutar: " + toplamTutar + "TL");
    System.out.println("KDV Tutarı: " + kdvliTutar + "TL");
}
    }
    
}
