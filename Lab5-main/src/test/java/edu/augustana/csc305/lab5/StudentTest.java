package edu.augustana.csc305.lab5;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentTest {

    /**
     * This test exercises the getters on Student by creating a Student
     * with some predefined data, and making sure calling `getX` methods
     * return the correct data.
     */
    @Test void whenConstructedWithData_gettersReturnThatData() {
        // First, we create a test student with some known data.
        Student student = new Student("Stu Dent", "123 Fake St", "Apt B",
                "Davenport", "IA", "12345");

        // The assertEquals(expected, actual) methods will compare the
        // expected value to the actual value, and fail the test if
        // the two are not equal.
        assertEquals("Stu Dent", student.getName());
        assertEquals("123 Fake St", student.getAddress1());
        assertEquals("Apt B", student.getAddress2());
        assertEquals("Davenport", student.getCity());
        assertEquals("12345", student.getZip());
    }
}
