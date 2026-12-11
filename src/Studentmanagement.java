import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Studentmanagement {
    ArrayList<String> registeredRollno = new ArrayList<>();
    HashMap<String, String> emailPassword = new HashMap<>();
    Scanner sc = new Scanner(System.in);
    ArrayList<Studentinfo> students = new ArrayList<>();

    void register() {
        Studentinfo s = new Studentinfo();

        while (true) {
            System.out.println("Enter your name: ");
            String name = sc.nextLine();
            boolean flag = true;
            if (name == null || name.trim().isEmpty()) {
                flag = false;
            }
            for (int i = 0; i < name.length(); i++) {
                char ch = name.charAt(i);
                if (!((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || ch == ' ')) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                s.setName(name);
                break;
            } else {
                System.out.println("Enter your name in a valid format");
            }
        }
        String email;
        while (true) {
            System.out.println("Enter your email: ");
            email = sc.nextLine();
            if (emailPassword.containsKey(email)) {
                System.out.println("Email id already registered");
                continue;
            }
            if (email != null && email.endsWith("@kongu.edu")) {
                s.setEmail(email);
                break;
            } else {
                System.out.println("Enter a valid institutional email id");
            }
        }
        while (true) {
            System.out.println("Enter your password: ");
            String password = sc.nextLine();
            if (password.isEmpty()) {
                System.out.println("Password should not be empty");
                continue;
            }
            if (password.length() < 8) {
                System.out.println("Password must contain atleast 8 characters");
                continue;
            }
            boolean upper = false;
            boolean lower = false;
            boolean special = false;
            boolean digit = false;
            for (int i = 0; i < password.length(); i++) {
                char ch = password.charAt(i);
                if (ch >= 'A' && ch <= 'Z') {
                    upper = true;
                } else if (ch >= 'a' && ch <= 'z') {
                    lower = true;
                } else if (ch >= '0' && ch <= '9') {
                    digit = true;
                } else {
                    special = true;
                }
            }
            if (upper && lower && digit && special) {
                s.setPassword(password);
                emailPassword.put(email, password);
                break;
            } else {
                System.out.println("Password must contain atleast one uppercase letter, lowercase letter, special character and a digit");
            }
        }

        while (true) {
            System.out.println("Enter your roll number: ");
            String rollno = sc.nextLine();
            if (registeredRollno.contains(rollno)) {
                System.out.println("Roll number already registered");
                continue;
            }
            if (rollno == null || rollno.trim().isEmpty()) {
                System.out.println("Roll number must not be empty");
                continue;
            }
            if (rollno.length() != 8) {
                System.out.println("Enter a valid roll number");
                continue;
            }
            boolean flag = true;
            for (int i = 0; i < rollno.length(); i++) {
                char ch = rollno.charAt(i);
                if (i == 0 || i == 1) {
                    if (!(ch >= '0' && ch <= '9')) {
                        flag = false;
                        break;
                    }
                } else if (i >= 2 && i <= 4) {
                    if (!(ch >= 'A' && ch <= 'Z')) {
                        flag = false;
                        break;
                    }
                } else if (i >= 5 && i <= 7) {
                    if (!(ch >= '0' && ch <= '9')) {
                        flag = false;
                        break;
                    }
                }
            }
            if (flag) {
                s.setRollno(rollno);
                registeredRollno.add(rollno);
                break;
            } else {
                System.out.println("Enter your roll number in a valid college format");
            }
        }
        while (true) {
            System.out.println("Enter your date of birth: ");
            String dob = sc.nextLine();
            if (dob == null || dob.trim().isEmpty()) {
                System.out.println("Date of birth should not be empty");
                continue;
            }
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
                LocalDate date = LocalDate.parse(dob, formatter);
                if (date.isAfter(LocalDate.now())) {
                    System.out.println("Date must not be a future date");
                    continue;
                }
                s.setDob(dob);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Please enter in DD/MM/YYYY format");
            }
        }
        students.add(s);
        System.out.println("Registration successful!");
    }

    public void login() {
            System.out.println("Enter your institutional email: ");
            String username = sc.nextLine();
            System.out.println("Enter your password: ");
            String password = sc.nextLine();
            if (emailPassword.containsKey(username) && emailPassword.get(username).equals(password)) {
                System.out.println("Welcome, " + username );
                home();
            } else {
                System.out.println("Invalid email or password");
                System.out.println("Redirecting to Main Menu...");
            }
        }
    public void home() {
        System.out.println("\n===== HOME DASHBOARD =====");
        System.out.println("Welcome to Student Management App");
    }
}


