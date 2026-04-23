import java.util.Scanner;

public class Add {

  Student[] students = new Student[100];
  int count = 0;
  Scanner sc = new Scanner(System.in);

  // STUDENT adds own data
  public void addStudent() {
    System.out.print("Enter ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Marks: ");
    int marks = sc.nextInt();

    students[count++] = new Student(id, name, marks);
    System.out.println("Student Added Successfully");
  }

  // STUDENT views own data
  public void viewStudentById() {
    System.out.print("Enter your ID: ");
    int id = sc.nextInt();

    for (int i = 0; i < count; i++) {
      if (students[i].id == id) {
        students[i].display();
        return;
      }
    }
    System.out.println("Student not found");
  }

  // ADMIN views all
  public void viewAll() {
    if (count == 0) {
      System.out.println("No data available");
      return;
    }
    for (int i = 0; i < count; i++) {
      students[i].display();
    }
  }

  // ADMIN updates student
  public void updateStudent() {
    System.out.print("Enter student ID to update: ");
    int id = sc.nextInt();

    for (int i = 0; i < count; i++) {
      if (students[i].id == id) {

        System.out.print("Enter new name: ");
        sc.nextLine();
        students[i].name = sc.nextLine();

        System.out.print("Enter new marks: ");
        students[i].marks = sc.nextInt();

        System.out.println("Student Updated Successfully");
        return;
      }
    }
    System.out.println("Student not found");
  }
}