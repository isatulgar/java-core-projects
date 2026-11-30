import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Grade_Average{
    public static void main(String[] args){
         System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        double matematik, fizik, biyoloji, kimya, edebiyat, tarih, muzik,resim;
        
        Scanner input = new Scanner(System.in);

        System.out.print("Matematik Dersi Sınav Notu:  " );
        matematik = input.nextDouble();
        if (matematik > 100 || matematik < 0) {
            System.out.println("Geçersiz Not girildi, Tekrar Deneyin!" + matematik);
            return;
        }

        System.out.print("Fizik Dersi Sınav Notu: ");
        fizik = input.nextDouble();
        if(fizik > 100 || fizik < 0){
            System.out.println("Geçersiz Not girildi, Tekrar Deneyin!" + fizik);
            return;
        }

        System.out.print("Biyoloji Dersi Sınav Notu: ");
        biyoloji = input.nextDouble();
        if (biyoloji > 100 || biyoloji < 0) {
            System.out.println("Geçersiz Not girildi, Tekrar Deneyin!" + biyoloji);
            return;
        }

        System.out.print("Kimya Dersi Sınav Notu: ");
        kimya = input.nextDouble();
        if(kimya >100 || kimya < 0){
            System.out.println("Geçersiz Not girildi, Tekrar Deneyin!" + kimya);
            return;
        }

        System.out.print("Edebiyat Dersi Sınav Notu:  ");
        edebiyat = input.nextDouble();
        if (edebiyat > 100 || edebiyat < 0) {
            System.out.println("Geçersiz Not girildi, Tekrar Deneyin!" + edebiyat);
            return;
        }

        System.out.print("Tarih Dersi Sınav Notu: ");
        tarih = input.nextDouble();
        if (tarih > 100 || tarih < 0) {
            System.out.println("Geçersiz Not girildi, Tekrar Deneyin!" + tarih);
            return;
        }

        System.out.print("Müzik Dersi Sınav Notu: ");
        muzik = input.nextDouble();
        if (muzik > 100 || muzik < 0) {
        System.out.println("Geçersiz Not girildi, Tekrar Deneyin!" + muzik);
            return;            
        }

        System.out.print("Resim Dersi Sınav Notu: ");
        resim = input.nextDouble();
        if (resim > 100 || resim < 0) {
        System.out.println("Geçersiz Not girildi, Tekrar Deneyin!" + resim);
            return;            
        }

        double ortalama = (matematik +  fizik + biyoloji + kimya + edebiyat + tarih + muzik + resim) / 8;

        if (ortalama <= 54.9) {
            System.out.println("Kaldın! Ortalamanız: "+ ortalama); 
        } else if (ortalama >= 55) {
            System.out.println("Geçtin! Ortalamınız: " + ortalama);
        }

    }

}
