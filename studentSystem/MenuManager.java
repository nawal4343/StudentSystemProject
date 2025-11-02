package studentSystem;



import java.util.Scanner;



public class MenuManager {

    private Scanner scanner;

    private RegistrationSystem system;

    

    public MenuManager() {

        this.scanner = new Scanner(System.in);

        this.system = new RegistrationSystem();

    }

    

    public void startProgram() {

        int choice;

        

        do {

            displayMenu();

            System.out.print("Enter your choice: ");

            

            try {

                choice = scanner.nextInt();

                scanner.nextLine();

                handleMenuChoice(choice);

            } catch (Exception e) {

                System.out.println("❌ Invalid input! Please enter a number.\n");

                scanner.nextLine();

                choice = 0;

            }

            

        } while (choice != 6);

        

        scanner.close();

    }

    

    private void displayMenu() {

        System.out.println("===== MENU =====");

        System.out.println("1. Enter Student Details");

        System.out.println("2. Enter Marks");

        System.out.println("3. Display Marks Info");

        System.out.println("4. Display Student Details");

        System.out.println("5. Modify Marks");

        System.out.println("6. Exit");

    }

    

    private void handleMenuChoice(int choice) {

        switch (choice) {

            case 1: addStudentDetails(); break;

            case 2: enterMarks(); break;

            case 3: displayMarksInfo(); break;

            case 4: displayStudentDetails(); break;

            case 5: modifyMarks(); break;

            case 6: exitProgram(); break;

            default: System.out.println("❌ Invalid choice! Please try again.\n");

        }

    }

    

    private void addStudentDetails() {

        System.out.print("Enter KKU ID (9 digits, starts with 4): ");

        String kkuId = scanner.nextLine();

        

        if (kkuId.length() != 9 || !kkuId.startsWith("4")) {

            System.out.println("❌ Invalid KKU ID! Must be 9 digits starting with 4.\n");

            return;

        }

        

        System.out.print("Enter student name: ");

        String name = scanner.nextLine();

        

        System.out.print("Number of last semester courses (1-5): ");

        int numCourses = scanner.nextInt();

        scanner.nextLine();

        

        if (numCourses < 1 || numCourses > 5) {

            System.out.println("❌ Invalid number of courses! Must be between 1-5.\n");

            return;

        }

        

        System.out.print("Is the student Graduate (G) or Undergraduate (U)? ");

        String type = scanner.nextLine().toUpperCase();

        

        Student student;

        if (type.equals("G")) {

            student = new GradStudent(kkuId, name, numCourses);

        } else if (type.equals("U")) {

            student = new UndergradStudent(kkuId, name, numCourses);

        } else {

            System.out.println("❌ Invalid student type! Please enter G or U.\n");

            return;

        }

        

        system.addStudent(student);

        System.out.println("☑ Student added successfully!\n");

    }

    

    private void enterMarks() {

        if (system.getStudentCount() == 0) {

            System.out.println("❌ No students available. Please add a student first.\n");

            return;

        }

        

        System.out.println("Select student number:");

        system.displayAllStudents();

        

        try {

            int studentIndex = scanner.nextInt() - 1;

            Student student = system.getStudent(studentIndex);

            

            if (student == null) {

                System.out.println("❌ Invalid student selection!\n");

                return;

            }

            

            System.out.println("Enter marks for " + student.getName() + ":");

            double[] marks = new double[student.getNumCourses()];

            

            for (int i = 0; i < student.getNumCourses(); i++) {

                System.out.print("Enter mark for course " + (i + 1) + " (0-100): ");

                double mark = scanner.nextDouble();

                

                if (mark < 0 || mark > 100) {

                    System.out.println("❌ Invalid mark! Must be between 0-100.\n");

                    return;

                }

                marks[i] = mark;

            }

            

            student.setMarks(marks);

            System.out.println("☑ Marks entered successfully!\n");

            

        } catch (Exception e) {

            System.out.println("❌ Invalid input!\n");

            scanner.nextLine();

        }

    }

    

    private void displayMarksInfo() {

        if (system.getStudentCount() == 0) {

            System.out.println("❌ No students available.\n");

            return;

        }

        

        System.out.println("Select student number:");

        system.displayAllStudents();

        

        try {

            int studentIndex = scanner.nextInt() - 1;

            Student student = system.getStudent(studentIndex);

            

            if (student == null) {

                System.out.println("❌ Invalid student selection!\n");

                return;

            }

            

            if (student.getMarks()[0] == 0 && student.calculateAverage() == 0) {

                System.out.println("❌ No marks available for this student.\n");

                return;

            }

            

            displayStudentMarks(student);

            

        } catch (Exception e) {

            System.out.println("❌ Invalid input!\n");

            scanner.nextLine();

        }

    }

    

    private void displayStudentMarks(Student student) {

        System.out.println("--- Marks Information ---");

        System.out.print("Marks: ");

        for (double mark : student.getMarks()) {

            System.out.print(mark + " ");

        }

        System.out.println("\nAverage: " + String.format("%.1f", student.calculateAverage()));

        System.out.println("Maximum: " + student.findMaxMark());

        System.out.println("Minimum: " + student.findMinMark());

        System.out.println(student.isPass() ? "☑ Pass" : "☒ Fail");

        System.out.println();

    }

    

    private void displayStudentDetails() {

        system.displayAllStudents();

    }

    

    private void modifyMarks() {

        if (system.getStudentCount() == 0) {

            System.out.println("❌ No students available.\n");

            return;

        }

        

        System.out.println("Select student number:");

        system.displayAllStudents();

        

        try {

            int studentIndex = scanner.nextInt() - 1;

            Student student = system.getStudent(studentIndex);

            

            if (student == null) {

                System.out.println("❌ Invalid student selection!\n");

                return;

            }

            

            System.out.println("Current marks for " + student.getName() + ":");

            double[] marks = student.getMarks();

            for (int i = 0; i < marks.length; i++) {

                System.out.println("Course " + (i + 1) + ": " + marks[i]);

            }

            

            System.out.println("Enter new marks:");

            for (int i = 0; i < student.getNumCourses(); i++) {

                System.out.print("Enter mark for course " + (i + 1) + " (0-100): ");

                double mark = scanner.nextDouble();

                

                if (mark < 0 || mark > 100) {

                    System.out.println("❌ Invalid mark! Must be between 0-100.\n");

                    return;

                }

                marks[i] = mark;

            }

            

            student.setMarks(marks);

            System.out.println("☑ Marks modified successfully!\n");

            

        } catch (Exception e) {

            System.out.println("❌ Invalid input!\n");

            scanner.nextLine();

        }

    }

    

    private void exitProgram() {

        System.out.println("Exiting program... Thank you!");

    }

}


