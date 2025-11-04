package edu.augustana.csc305.lab5.ui;

import edu.augustana.csc305.lab5.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class RegistrationModel {

    private final ObservableList<Student> students = FXCollections.observableArrayList();

    public static RegistrationModel testData() {
        RegistrationModel model = new RegistrationModel();
        model.addStudent(new Student("Stu Dent",
                "123 Fake St", "", "Rock Island", "IL", "61201"));
        model.addStudent(new Student("Fake Fakerson",
                "333 Example Ave", "", "Rock Island", "IL", "61201"));
        model.addStudent(new Student("Testy McTester",
                "321 Test Dr", "", "Rock Island", "IL", "61201"));
        return model;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public ObservableList<Student> getStudents() {
        return students;
    }

    public void clearStudents() {
        students.clear();
    }

    public void setStudents(List<Student> students) {
        this.students.clear();
        this.students.addAll(students);
    }
}
