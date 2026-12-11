import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Studentmanagement sm = new Studentmanagement();
        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT APP =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.println("Enter your option: ");
            int op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    sm.register();
                    break;
                case 2:
                    sm.login();
                    break;
                case 3:
                    System.out.println("Thank you. Exiting..");
                    return;
                default:
                    System.out.println("Enter a valid option");
            }
        }
    }
}