import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    Login login = new Login();
    Add service = new Add();

    System.out.println("Login As:");
    System.out.println("1. Admin");
    System.out.println("2. Student");
    int choice = sc.nextInt();

    System.out.print("Username: ");
    String uname = sc.next();
    System.out.print("Password: ");
    String pwd = sc.next();

    if (choice == 1 && login.adminlogin(uname, pwd)) {
      boolean exit = false;

      while (!exit) {
        System.out.println("\n--- ADMIN MENU ---");
        System.out.println("1. View All Students");
        System.out.println("2. Update Student");
        System.out.println("3. Exit");

        int ch = sc.nextInt();

        switch (ch) {
          case 1:
            service.viewAll();
            break;
          case 2:
            service.updateStudent();
            break;
          case 3:
            exit = true;
            break;
          default:
            System.out.println("Invalid option");
        }
      }
    }

    else if (choice == 2 && login.studlogin(uname, pwd)) {
      boolean exit = false;

      while (!exit) {
        System.out.println("\n--- STUDENT MENU ---");
        System.out.println("1. Add My Data");
        System.out.println("2. View My Data");
        System.out.println("3.Change Password");
        System.out.println("4. Exit");

        int ch = sc.nextInt();

        switch (ch) {
          case 1:
            service.addStudent();
            break;
          case 2:
            service.viewStudentById();
            break;
          case 3:
            login.changePassword();
          case 4:
            exit = true;
            break;
          default:
            System.out.println("Invalid option");
        }
      }

    }

    else {
      System.out.println("Invalid Login Credentials");
    }
  }
}