import java.util.Scanner;

/**
 * ============================================================
 * Student Record Management System
 * ============================================================
 * Course    : Programming 1
 * Purpose   : Manage student records — add, update, view
 *
 * HOW TO RUN:
 *   1. Save this file as StudentManagement.java
 *   2. Open a terminal in the same folder
 *   3. Compile : javac StudentManagement.java
 *   4. Run     : java StudentManagement
 *   5. Follow the on-screen menu to manage student records
 * ============================================================
 */
public class StudentManagement {

    // -------------------------------------------------------
    // STATIC VARIABLES — shared across entire class
    // -------------------------------------------------------

    /** Maximum number of students the system can hold */
    static final int MAX_STUDENTS = 100;

    /** Tracks total number of students currently stored */
    static int totalStudents = 0;

    // Per-student data stored in parallel static arrays
    static int[]    studentIds   = new int[MAX_STUDENTS];
    static String[] studentNames = new String[MAX_STUDENTS];
    static int[]    studentAges  = new int[MAX_STUDENTS];
    static double[] studentGrades = new double[MAX_STUDENTS];

    // -------------------------------------------------------
    // MAIN — Entry point and administrator menu loop
    // -------------------------------------------------------

    /**
     * Displays the administrator menu and routes input
     * to the appropriate operation.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        printWelcome();

        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine().trim();

            // Validate menu choice is numeric
            if (!input.matches("[1-4]")) {
                System.out.println("\n[ERROR] Invalid choice. Please enter 1, 2, 3, or 4.\n");
                continue;
            }

            int choice = Integer.parseInt(input);

            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    updateStudent(scanner);
                    break;
                case 3:
                    viewStudent(scanner);
                    break;
                case 4:
                    System.out.println("\nExiting system. Goodbye!\n");
                    running = false;
                    break;
            }
        }

        scanner.close();
    }

    // -------------------------------------------------------
    // MENU DISPLAY METHODS
    // -------------------------------------------------------

    /**
     * Prints the welcome banner shown at program startup.
     */
    static void printWelcome() {
        System.out.println("=============================================");
        System.out.println("    Student Record Management System        ");
        System.out.println("=============================================");
        System.out.println("  Manage student records with ease.         ");
        System.out.println("=============================================\n");
    }

    /**
     * Prints the main administrator menu.
     */
    static void printMenu() {
        System.out.println("--------- ADMINISTRATOR MENU ---------");
        System.out.println("  1. Add New Student");
        System.out.println("  2. Update Student Information");
        System.out.println("  3. View Student Details");
        System.out.println("  4. Exit");
        System.out.println("--------------------------------------");
    }

    // -------------------------------------------------------
    // CORE OPERATIONS
    // -------------------------------------------------------

    /**
     * Adds a new student to the system.
     * Prompts for ID, name, age, and grade.
     * Validates all inputs and checks for duplicate IDs.
     *
     * @param scanner the Scanner for reading user input
     */
    static void addStudent(Scanner scanner) {
        System.out.println("\n--- Add New Student ---");

        // Check capacity
        if (totalStudents >= MAX_STUDENTS) {
            System.out.println("[ERROR] System is full. Cannot add more students.\n");
            return;
        }

        // --- Student ID ---
        System.out.print("Enter Student ID (positive integer): ");
        int id = parsePositiveInt(scanner.nextLine().trim());
        if (id == -1) {
            System.out.println("[ERROR] Invalid ID. Must be a positive whole number.\n");
            return;
        }

        // Check for duplicate ID
        if (findStudentIndex(id) != -1) {
            System.out.println("[ERROR] Student ID " + id + " already exists. Use Update to modify.\n");
            return;
        }

        // --- Student Name ---
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("[ERROR] Name cannot be empty.\n");
            return;
        }

        // --- Student Age ---
        System.out.print("Enter Student Age: ");
        int age = parsePositiveInt(scanner.nextLine().trim());
        if (age == -1 || age > 120) {
            System.out.println("[ERROR] Invalid age. Must be a positive number (1-120).\n");
            return;
        }

        // --- Student Grade ---
        System.out.print("Enter Student Grade (0.0 - 100.0): ");
        double grade = parseGrade(scanner.nextLine().trim());
        if (grade == -1) {
            System.out.println("[ERROR] Invalid grade. Must be a number between 0.0 and 100.0.\n");
            return;
        }

        // Store student in parallel arrays
        studentIds[totalStudents]    = id;
        studentNames[totalStudents]  = name;
        studentAges[totalStudents]   = age;
        studentGrades[totalStudents] = grade;
        totalStudents++;

        System.out.println("[SUCCESS] Student added successfully!");
        System.out.println("          Total students in system: " + totalStudents + "\n");
    }

    /**
     * Updates an existing student's name, age, or grade.
     * Looks up the student by ID before allowing edits.
     * Pressing Enter with no input skips a field (keeps current value).
     *
     * @param scanner the Scanner for reading user input
     */
    static void updateStudent(Scanner scanner) {
        System.out.println("\n--- Update Student Information ---");

        if (totalStudents == 0) {
            System.out.println("[ERROR] No students in the system yet.\n");
            return;
        }

        System.out.print("Enter Student ID to update: ");
        int id = parsePositiveInt(scanner.nextLine().trim());
        if (id == -1) {
            System.out.println("[ERROR] Invalid ID entered.\n");
            return;
        }

        int index = findStudentIndex(id);
        if (index == -1) {
            System.out.println("[ERROR] Student ID " + id + " not found in the system.\n");
            return;
        }

        // Show current values before updating
        System.out.println("\nCurrent details for Student ID " + id + ":");
        printStudentRecord(index);
        System.out.println("(Press Enter to keep current value)\n");

        // --- Update Name ---
        System.out.print("New Name [" + studentNames[index] + "]: ");
        String newName = scanner.nextLine().trim();
        if (!newName.isEmpty()) {
            studentNames[index] = newName;
        }

        // --- Update Age ---
        System.out.print("New Age [" + studentAges[index] + "]: ");
        String ageInput = scanner.nextLine().trim();
        if (!ageInput.isEmpty()) {
            int newAge = parsePositiveInt(ageInput);
            if (newAge == -1 || newAge > 120) {
                System.out.println("[WARNING] Invalid age entered — age not updated.");
            } else {
                studentAges[index] = newAge;
            }
        }

        // --- Update Grade ---
        System.out.print("New Grade [" + studentGrades[index] + "]: ");
        String gradeInput = scanner.nextLine().trim();
        if (!gradeInput.isEmpty()) {
            double newGrade = parseGrade(gradeInput);
            if (newGrade == -1) {
                System.out.println("[WARNING] Invalid grade entered — grade not updated.");
            } else {
                studentGrades[index] = newGrade;
            }
        }

        System.out.println("\n[SUCCESS] Student ID " + id + " updated successfully!");
        System.out.println("Updated record:");
        printStudentRecord(index);
        System.out.println();
    }

    /**
     * Views the details of a specific student by ID,
     * or displays all students if the user enters 0.
     *
     * @param scanner the Scanner for reading user input
     */
    static void viewStudent(Scanner scanner) {
        System.out.println("\n--- View Student Details ---");

        if (totalStudents == 0) {
            System.out.println("[ERROR] No students in the system yet.\n");
            return;
        }

        System.out.print("Enter Student ID (or 0 to view ALL students): ");
        String input = scanner.nextLine().trim();

        int id = parseNonNegativeInt(input);
        if (id == -1) {
            System.out.println("[ERROR] Invalid input. Please enter a valid Student ID or 0.\n");
            return;
        }

        if (id == 0) {
            // Display all students
            System.out.println("\n========== ALL STUDENT RECORDS ==========");
            System.out.println("Total students: " + totalStudents);
            System.out.println("-----------------------------------------");
            for (int i = 0; i < totalStudents; i++) {
                printStudentRecord(i);
                System.out.println("-----------------------------------------");
            }
            System.out.println();
        } else {
            // Display specific student
            int index = findStudentIndex(id);
            if (index == -1) {
                System.out.println("[ERROR] Student ID " + id + " not found in the system.\n");
                return;
            }
            System.out.println("\n===== STUDENT RECORD =====");
            printStudentRecord(index);
            System.out.println("==========================\n");
        }
    }

    // -------------------------------------------------------
    // HELPER METHODS
    // -------------------------------------------------------

    /**
     * Searches for a student by ID using linear search.
     *
     * @param id the student ID to search for
     * @return the array index of the student, or -1 if not found
     */
    static int findStudentIndex(int id) {
        for (int i = 0; i < totalStudents; i++) {
            if (studentIds[i] == id) {
                return i;
            }
        }
        return -1; // not found
    }

    /**
     * Prints a formatted record for the student at the given index.
     *
     * @param index the position of the student in the arrays
     */
    static void printStudentRecord(int index) {
        System.out.println("  ID    : " + studentIds[index]);
        System.out.println("  Name  : " + studentNames[index]);
        System.out.println("  Age   : " + studentAges[index]);
        System.out.printf ("  Grade : %.2f%n", studentGrades[index]);
        System.out.println("  Letter: " + getLetterGrade(studentGrades[index]));
    }

    /**
     * Converts a numeric grade to a letter grade.
     *
     * @param grade the numeric grade (0.0 - 100.0)
     * @return the corresponding letter grade (A, B, C, D, F)
     */
    static String getLetterGrade(double grade) {
        if (grade >= 90) return "A";
        if (grade >= 80) return "B";
        if (grade >= 70) return "C";
        if (grade >= 60) return "D";
        return "F";
    }

    /**
     * Parses and validates a positive integer from a string.
     *
     * @param input the string to parse
     * @return the integer value if valid and positive, otherwise -1
     */
    static int parsePositiveInt(String input) {
        try {
            int value = Integer.parseInt(input);
            return (value > 0) ? value : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Parses and validates a non-negative integer (0 or greater).
     *
     * @param input the string to parse
     * @return the integer value if valid and >= 0, otherwise -1
     */
    static int parseNonNegativeInt(String input) {
        try {
            int value = Integer.parseInt(input);
            return (value >= 0) ? value : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Parses and validates a grade value between 0.0 and 100.0.
     *
     * @param input the string to parse
     * @return the grade value if valid, otherwise -1
     */
    static double parseGrade(String input) {
        try {
            double value = Double.parseDouble(input);
            return (value >= 0.0 && value <= 100.0) ? value : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
