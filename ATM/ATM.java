import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
public  class ATM{
    public static void main(String[] args) {
               System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        int bakiye = 1000, input, miktar;
        Scanner scan = new Scanner(System.in);

        System.out.println("BIG Banka Hoşgeldiniz ! ");
        System.out.println("Güncel Bakiye1niz : " + bakiye + "TL");

        while (bakiye > 0) { 
            System.out.println("");
            System.out.println("Yapmak istediginiz işlemi seçiniz : ");
            System.out.println("1-) Para Yatır ");
            System.out.println("2-) Para Çek ");
            System.out.println("3-) Bakiye Sorgula");
            System.out.println("4-) Çıkış Yap ");
            input = scan.nextInt();

            if (input == 1) {
                System.out.print("Yatırmak istediginiz miktar : ");
                miktar = scan.nextInt();
                bakiye += miktar;
            }else if (input == 2) {
                System.out.print("Çekmek istediginiz miktar : ");
                miktar = scan.nextInt();
                if(miktar > bakiye){
                    System.out.println("Yetersiz Bakiye !");
                }else{
                    bakiye -= miktar;
                }
            }else if (input == 3) {
                System.out.println("Günecel Bakiyeniz : " + bakiye + "TL");
            }else if (input == 4) {
                System.out.println("Çıkış Yapılıyor !!");
                break;
            }else{
                System.out.println("Geçersiz bir işlem girdiniz !");
            }
        }
        System.out.println("Tekrar Bekleriz ! ");
    }
}
