package edu.augustana.csc305.lab5.ui;

import edu.augustana.csc305.lab5.Student;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(ApplicationExtension.class)
public class StudentInfoViewTest {
    @Test
    public void whenStudentIsSet_modelIsUpdated() {
        // given
        Student s = new Student("Stu Dent", "123 Fake St", "Apt B",
                "Davenport", "IA", "12345");
        StudentInfoView view = new StudentInfoView();

        // when
        view.setStudent(s);
        Student built = view.buildStudent();

        // then
        assertEquals("Stu Dent", built.getName());
        assertEquals("123 Fake St", built.getAddress1());
        assertEquals("Apt B", built.getAddress2());
        assertEquals("Davenport", built.getCity());
        assertEquals("IA", built.getState());
        assertEquals("12345", built.getZip());
    }
}
