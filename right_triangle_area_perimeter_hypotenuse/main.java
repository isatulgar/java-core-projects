import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main{

    public static void main(String[] args){
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        double akenar, bkenar, ckenar;
        Scanner input = new Scanner(System.in);

        System.out.print("A kenar uzunlugunu giriniz: ");
        akenar = input.nextDouble();

        System.out.print("B kenar uzunlugunu giriniz: ");
        bkenar = input.nextDouble();

        System.out.print("C kenar uzunlugunu giriniz: ");
        ckenar = input.nextDouble();

        double uformul = (akenar + bkenar + ckenar) /2;
        double ucgencevre = akenar + bkenar + ckenar;
        System.out.println("Üçgenin çevresi: " + ucgencevre);
        
        double enBuyuk = Math.max(akenar, Math.max(bkenar, ckenar));
        double digerToplamKareler;

        if (enBuyuk == akenar) {
            digerToplamKareler = (bkenar * bkenar) + (ckenar * ckenar);
        }else if(enBuyuk == bkenar){
            digerToplamKareler = (akenar * akenar) + (ckenar * ckenar);
        }else{
            digerToplamKareler = (akenar * akenar) + (bkenar * bkenar);
        }

        double enBuyukKare = enBuyuk * enBuyuk;
        double epsilon = 0.0001;

        if (Math.abs(enBuyukKare - digerToplamKareler) < epsilon) {
            System.out.println("Bu bir dik üçgendir. Hipotenüs: " + enBuyuk);
        }else{
            System.out.println("Bu bir dik üçgen degildir, hipotenüs hesaplanmaz");
        }

        double alan = Math.sqrt(uformul *(uformul - akenar) * (uformul - bkenar) * (uformul - ckenar));
        System.out.println("Üçgenin Alanı: " + alan);
    }

}

