import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n===== Student Registration System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice;

            // Input validation to avoid InputMismatchException
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    dao.addStudent(name, email, course);
                    break;

                case 2:
                    dao.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID to Update: ");
                    int uid;

                    try {
                        uid = Integer.parseInt(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("Invalid ID!");
                        continue;
                    }

                    System.out.print("New Name: ");
                    name = sc.nextLine();

                    System.out.print("New Email: ");
                    email = sc.nextLine();

                    System.out.print("New Course: ");
                    course = sc.nextLine();

                    dao.updateStudent(uid, name, email, course);
                    break;

                case 4:
                    System.out.print("Enter Student ID to Delete: ");
                    int did;

                    try {
                        did = Integer.parseInt(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("Invalid ID!");
                        continue;
                    }

                    dao.deleteStudent(did);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Option! Try again.");
            }
        }
    }
}
