import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManagement sm = new StudentManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Management System (Console) ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    sm.addStudent(new Student(roll, name, age, marks));
                    System.out.println("✅ Student Added!");
                    break;

                case 2:
                    System.out.println("\nAll Students:");
                    for (Student s : sm.getAllStudents()) {
                        System.out.println(s);
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll No to Search: ");
                    int searchRoll = sc.nextInt();
                    Student found = sm.searchStudent(searchRoll);
                    if (found != null) {
                        System.out.println("✅ Found: " + found);
                    } else {
                        System.out.println("⚠ Student not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll No to Update: ");
                    int upRoll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String upName = sc.nextLine();
                    System.out.print("Enter New Age: ");
                    int upAge = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    double upMarks = sc.nextDouble();

                    if (sm.updateStudent(upRoll, upName, upAge, upMarks)) {
                        System.out.println("✅ Student Updated!");
                    } else {
                        System.out.println("⚠ Student not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll No to Delete: ");
                    int delRoll = sc.nextInt();
                    if (sm.deleteStudent(delRoll)) {
                        System.out.println("✅ Student Deleted!");
                    } else {
                        System.out.println("⚠ Student not found!");
                    }
                    break;

                case 6:
                    System.out.println("👋 Exiting Console Version...");
                    sc.close();
                    return;

                default:
                    System.out.println("⚠ Invalid Choice!");
            }
        }
    }
}

