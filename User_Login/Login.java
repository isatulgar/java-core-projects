import java.util.Scanner;

public class Login{

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String user, password;
        
        System.out.println("Enter your username : ");
        user = scan.nextLine();
        System.out.println("Enter your password: ");
        password = scan.nextLine();

        if (user.equals("java") && password.equals("123") ) {
            System.out.println("You have logged in successfully.");
        }else{
            System.out.println("Your username or password is incorrect.");
            
        }


    }
}
