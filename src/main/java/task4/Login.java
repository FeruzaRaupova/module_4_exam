package task4;


import java.time.LocalTime;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Login {
    static Scanner scanner = new Scanner(System.in);
    static User user;
    static LocalTime blockedTime;
    static int count = 0;

    public static void main(String[] args) {

        while (true) {
            System.out.print("""
                    1. Registration
                    2. Login
                    0. Exit
                    """);
            System.out.print("Choose: ");
            int menu;
            try {
                menu = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Faqat raqam kiriting!");
                continue;
            }
            switch (menu) {
                case 1 -> registration();
                case 2 -> login();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Noto'g'ri raqam!!!!");
            }
        }

    }

    public static boolean checkPhone(String phone) {
        System.out.println("Telefon raqam kiriting: ");
        phone = scanner.nextLine();
        String regex = "^\\+998(90|91|93|94|99|77)\\d{7}$";
        Pattern pattern = Pattern.compile(regex);
    }


    public static void registration() {
        System.out.print("Full name: ");
        String name = scanner.nextLine();
        System.out.print("Phone (+998...): ");
        String phone = scanner.nextLine();
        if (!checkPhone(phone)) {
            System.out.println("Telefon format noto'g'ri!");
            return;
        }
        System.out.print("Password: ");
        String pass = scanner.nextLine();
        user = new User(name, phone, pass);
        System.out.println("Registration successful!");
    }

    public static void login() {
        if (user == null) {
            System.out.println("Avval registration qiling!");
            return;
        }
        if (blockedTime != null && blockedTime.isAfter(LocalTime.now())) {
            System.out.println("Siz vaqtincha bloklangansiz!");
            return;
        }
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        if (!user.getPhoneNumber().equals(phone)) {
            System.out.println("Telefon xato!");
            return;
        }
        System.out.print("Password: ");
        String pass = scanner.nextLine();
        while (!user.getPassword().equals(pass)) {
            count++;
            if (count >= 3) {
                blockedTime = LocalTime.now().plusHours(1);
                System.out.println("3 marta xato! 1 soatga bloklandingiz!");
                return;
            }
            System.out.print("Parol xato, qayta kiriting: ");
            pass = scanner.nextLine();
        }
        count = 0;
        System.out.println("Xush kelibsiz, " + user.getFullName());
    }
}
