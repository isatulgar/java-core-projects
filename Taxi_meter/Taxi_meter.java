import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Taxi_meter{
    public static void main(String[] args) {
         System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        Scanner input = new Scanner(System.in);    
        double tutar;
        double minTutar = 20;
        double  acilisucreti = 10;
        double km = 2.20;

        System.out.println("Hoşgeldiniz !!");
        System.out.print("Gidilecek Yer (KM):  ");
        double kac_km = input.nextDouble();

        if (kac_km <= 0) {
            System.out.println("Yolculuk İptal Edildi!");
        } else if (kac_km < 10 ) {
            System.out.println("Ödenecek Tutar: " + minTutar + "TL");
            System.out.println("Yolculuk Sona erdi! Teşekkürler.");
        }else if(kac_km > 9){
            tutar = (kac_km  * km ) + acilisucreti;
            System.out.println("Ödenecek Tutar: " + tutar + "TL");
            System.out.println("Yolculuk Sona erdi! Teşekkürler.");

        }
    
    }

}
