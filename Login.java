import java.util.Scanner;

public class Login {

  private final String adminusername = "admin";
  private String adminpassword = "1234";

  boolean adminlogin(String uname, String pwd) {
    return adminusername.equals(uname) && adminpassword.equals(pwd);
  }

  public boolean studlogin(String u, String p) {
    return u.equals(p);
  }

  public void changePassword() {
    Scanner s = new Scanner(System.in);
    System.out.println("Enter old Password");
    String oldPwd = s.next();
    if (!adminpassword.equals(oldPwd)) {
      System.out.println("Old Password Is In Correct");

    }
    System.out.println("Enter New Password ");
    String newPwd = s.next();
    System.out.println("New Password Is Changed Successfully");
  }
}
