// Main.java — pass sc into each call, close only once at the end
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Hospital h = new Hospital();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Hospital Management System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Delete Patient");
            System.out.println("4. Display All Patients");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    h.addPatient(sc);
                    break;
                case 2:
                    h.searchPatient(sc);
                    break;
                case 3:
                    h.deletePatient(sc);
                    break;
                case 4:
                    h.displayPatients();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}