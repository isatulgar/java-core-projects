import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        
        double alan, cevre, dilimAlani;
        double pi = Math.PI;
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome! Yapacağınız YarıÇap Girdi ile Dairenin Alanını ve Çevresini Hesaplayacağız!");
        System.out.print("Lütfen YarıÇapı Giriniz. r: ");
        double r = input.nextDouble();

        alan = (pi * r * r);
        System.out.println("Dairenin Alanı: " + alan);
        cevre = (2 * pi * r);
        System.out.println("Dairenin Çevresi: " + cevre);
        System.out.print("a merkez açısını giriniz: ");
        double a = input.nextDouble();

        if (a < 0 || a > 360) {
            System.out.println("Geçersiz açı: merkez açısı 0 ile 360 derece arasında olmalıdır.");
        } else {
            dilimAlani = (pi * (r * r) * a) / 360;
            System.out.println("Dilim alanı: " + dilimAlani);
        }
    }
}
