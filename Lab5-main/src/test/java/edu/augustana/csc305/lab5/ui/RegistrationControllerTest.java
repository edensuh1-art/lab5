package edu.augustana.csc305.lab5.ui;

import edu.augustana.csc305.lab5.Student;
import edu.augustana.csc305.lab5.serialization.StudentSaver;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(ApplicationExtension.class)
public class RegistrationControllerTest {

    // The RegistrationController needs a Stage. This test class is using
    // TestFX to set up JavaFX objects in a test environment. The Stage
    // will be injected in the `start` method below, and we will set it
    // as a class data member to make it available for tests.
    private Stage stage;

    // Methods annotated with @Start are called before each test is run.
    @Start void start(Stage stage) {
        this.stage = stage;
    }

    /**
     * This test checks that the controller sends the correct data to
     * its backing {@link StudentSaver} when a save is requested.
     */
    @Test public void whenSavingDataAfterAddingStudents_dataIsWrittenToSaver() throws IOException {
        // We use Mockito to create a fake implementation of the StudentSaver interface.
        StudentSaver mockSaver = mock(StudentSaver.class);

        // Create a model and the controller we will test.
        RegistrationModel model = new RegistrationModel();
        RegistrationController controller = new RegistrationController(stage, model, mockSaver);

        // Define a list of test student data.
        List<Student> testStudents = Arrays.asList(
                new Student("Test 1", "123 Fake St", "Apt B",
                        "Rock Island", "IL", "12345"),
                new Student("Test 2", "123 Example Rd", "",
                        "Rock Island", "IL", "12345"),
                new Student("Test 3", "111 Fake Dr", "No. 5",
                        "Davenport", "IA", "54321"));

        // Set the test data on the registration model.
        for (Student student : testStudents) {
            model.addStudent(student);
        }

        // Save the students to some fake location. This should call the backing
        // mock StudentSaver, which won't actually do anything, but will remember
        // the arguments it was called with.
        File saveLocation = new File("/test/location");
        controller.saveStudents(saveLocation);

        // After the save call, verify that the mock StudentSaver was called with
        // the fake save location and the list of test data we set on the model.
        verify(mockSaver).saveStudents(saveLocation, testStudents);
    }

    /**
     * This test checks that when the controller loads data from a {@link StudentSaver}, it
     * correctly populates the backing model.
     */
    @Test public void afterLoadingDataFromSaver_dataIsLoadedToModel() throws IOException, ClassNotFoundException {
        // Again we use Mockito to create a fake StudentSaver. This time, instead of
        // verifying it was called with certain arguments, we will set it up to respond
        // to a call with some test data.
        StudentSaver mockSaver = mock(StudentSaver.class);

        // Create a model and controller to test.
        RegistrationModel model = new RegistrationModel();
        RegistrationController controller = new RegistrationController(stage, model, mockSaver);

        // As before, create some test data...
        List<Student> testStudents = Arrays.asList(
                new Student("Test 1", "123 Fake St", "Apt B",
                        "Rock Island", "IL", "12345"),
                new Student("Test 2", "123 Example Rd", "",
                        "Rock Island", "IL", "12345"),
                new Student("Test 3", "111 Fake Dr", "No. 5",
                        "Davenport", "IA", "54321"));

        // ... but this time, tell our mock StudentSaver to respond to a `loadStudents`
        // call with our test data.
        File loadLocation = new File("/test/location");
        when(mockSaver.loadStudents(loadLocation)).thenReturn(testStudents);

        // Now we ask the controller to load students, and verify that it set the backing
        // model according to the test data the mock StudentSaver returned.
        controller.loadStudents(loadLocation);
        assertEquals(testStudents, model.getStudents());
    }
}
