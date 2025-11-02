package studentSystem;



import java.util.ArrayList;



public class RegistrationSystem {

    private ArrayList<Student> students;

    

    public RegistrationSystem() {

        students = new ArrayList<>();

    }

    

    public void addStudent(Student student) {

        students.add(student);

    }

    

    public void displayAllStudents() {

        if (students.isEmpty()) {

            System.out.println("No students available.\n");

            return;

        }

        

        System.out.println("--- Student Details ---");

        for (int i = 0; i < students.size(); i++) {

            Student s = students.get(i);

            String type = (s instanceof UndergradStudent) ? "Undergraduate" : "Graduate";

            System.out.println((i + 1) + ". " + s.getName() + " (" + s.getKkuId() + ") - " + type);

        }

        System.out.println();

    }

    

    public Student getStudent(int index) {

        if (index >= 0 && index < students.size()) {

            return students.get(index);

        }

        return null;

    }

    

    public int getStudentCount() {

        return students.size();

    }

} 