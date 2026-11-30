import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

      double armut = 2.14, elma = 3.67, domates = 1.11, muz = 0.95, patlican = 5.00, total, kg, armutToplam, elmaToplam, domatesToplam, muzToplam, patlicanToplam;

        Scanner input = new Scanner(System.in);
        System.out.print("Kaç kilo Armut aldınız: ");
        kg = input.nextDouble();
        armutToplam = kg * armut;

        System.out.print("Kaç Kilo Elma Aldınız: ");
        kg = input.nextDouble();
        elmaToplam = kg * elma;

        System.out.print("Kaç Kilo Domates Aldınız: ");
        kg = input.nextDouble();
        domatesToplam = kg * domates;

        System.out.print("Kaç Kilo Muz Aldınız: ");
        kg = input.nextDouble();
        muzToplam = kg * muz;

        System.out.print("Kaç Kilo Patlıcan Aldınız: ");
        kg = input.nextDouble();
        patlicanToplam = kg * patlican;

        if (armutToplam < 0 || elmaToplam < 0 || domatesToplam < 0 || muzToplam < 0 || patlicanToplam < 0) {
            System.out.println("Negatif değer girildi, program sonlandırılıyor.");
        }else {
        total = armutToplam + elmaToplam + domatesToplam + muzToplam + patlicanToplam;
        System.out.println("Toplam Tutar: " + total + "₺");
        System.out.println("Alışverinizi Tamamladınız! İyi Günler Dileriz!");
}

    }
}
