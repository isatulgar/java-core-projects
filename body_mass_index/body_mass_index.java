import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        double kg, boyMetre, indeks;
        System.out.println("Hoşgeldiniz. Sizden Aldığımız Veriler ile Vücut İndeksinizi Hesaplayacağız!");
        Scanner input = new Scanner(System.in);

        System.out.print("Vücut Ağırlığınızı Giriniz (KG): ");
        kg = input.nextDouble();

        System.out.print("Boyunuzu Giriniz (Metre cinsinden, örn: 1.72): ");
        boyMetre = input.nextDouble();
        indeks = kg / (boyMetre * boyMetre);
        System.out.println("Vücut İndeksiniz: " + indeks);

        if (indeks < 18.5) {
            System.out.println("Düşük Kilolu");
        } else if (indeks <= 24.9) {
            System.out.println("Normal Kilolu! Sağlıklı!");
        } else if (indeks <= 29.9) {
            System.out.println("Fazla Kilolu!!");
        } else if (indeks <= 39.9) {
            System.out.println("Obez");
        } else {
            System.out.println("Aşırı Obez!!");
        }
    }
}
