import java.util.ArrayList;

public class StudentManagement {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student searchStudent(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) return s;
        }
        return null;
    }

    public boolean updateStudent(int rollNo, String name, int age, double marks) {
        Student s = searchStudent(rollNo);
        if (s != null) {
            s.setName(name);
            s.setAge(age);
            s.setMarks(marks);
            return true;
        }
        return false;
    }

    public boolean deleteStudent(int rollNo) {
        Student s = searchStudent(rollNo);
        if (s != null) {
            students.remove(s);
            return true;
        }
        return false;
    }
}

