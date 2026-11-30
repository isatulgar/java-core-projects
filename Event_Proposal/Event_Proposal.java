import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int sıcaklık;
        System.out.print("Hava Sıcaklıgını Giriniz : ");
        sıcaklık = scan.nextInt();

        if (sıcaklık > 30) {
            System.out.println("Bu havada yüzmeye gidilir !");
        }else if (sıcaklık <= 30 && sıcaklık >= 5) {
            System.out.println("Bu havada sinemaya gidilir !");
        }else{
            System.out.println("Bu havada en iyi kayağa gidilir !");
        }
    }
}
