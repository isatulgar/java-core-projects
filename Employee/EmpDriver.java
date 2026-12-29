import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class EmpDriver {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        Scanner scanner = new Scanner(System.in);

        System.out.print("Kaç çalışan girilecek: ");
        int count = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < count; i++) {
            System.out.println("\n" + (i + 1) + ". çalışan bilgileri:");

            System.out.print("Ad soyad: ");
            String name = scanner.nextLine();

            System.out.print("İşe giriş yılı: ");
            int hireYear = scanner.nextInt();

            System.out.print("Çalışma saati: ");
            int workHours = scanner.nextInt();

            System.out.print("Maaş: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();

            Employee emp = new Employee(name, salary, workHours, hireYear);

            double totalWithTaxAndBonus = emp.getSalary() - emp.tax() + emp.bonus();
            double totalWithRaise = emp.getSalary() + emp.raiseSalary();

            System.out.println();
            System.out.println(emp);
            System.out.println("Salary with tax and bonus: " + totalWithTaxAndBonus);
            System.out.println("Total Salary with the raise of salary: " + totalWithRaise);
        }

        scanner.close();
    }
}