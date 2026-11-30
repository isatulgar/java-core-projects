import java.util.Scanner;

public class Flightticketcalculator{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int km, age, type;
        
        System.out.print("Enter the distance :");
        km = scan.nextInt();
        
        System.out.print("Enter your age : ");
        age = scan.nextInt();

        System.out.print("Please select your travel type (1 = One-way, 2 = Round trip)");
        type = scan.nextInt();
        
        double normalPrice, agediscount, TypeDiscount;

        if(km > 0 && age > 0 && (type == 1 || type == 2)){
            normalPrice = km * 0.10;

            if (age < 12) {
                agediscount = normalPrice * 0.50; // İndirim oranını hesaplıyorum
            }else if(age >= 12 && age <= 24){
                agediscount = normalPrice * 0.10;
            }else if (age >= 65) {
                agediscount = normalPrice * 0.30;
            }else{
                agediscount = 0;
            }
            
            normalPrice -= agediscount;// Fiyattan indirim payımı çıkarıyorum.
       
            if (type == 2) {
                TypeDiscount = normalPrice * 0.20;
                normalPrice = (normalPrice - TypeDiscount) * 2;
            }

            System.out.println("Ticket price : " + normalPrice + "$");
        }else{
            System.out.println("The values ​​you entered are incomplete or incorrect. Please try again!");
        }
    
    
    }
    
}
