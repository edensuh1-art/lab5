package edu.augustana.csc305.lab5;

import edu.augustana.csc305.lab5.serialization.SerializableSaver;
import edu.augustana.csc305.lab5.ui.RegistrationController;
import edu.augustana.csc305.lab5.ui.RegistrationModel;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Lab5App extends Application {

    @Override public void start(Stage stage) {
        RegistrationController regController = new RegistrationController(stage,
                RegistrationModel.testData(), new SerializableSaver());
        Scene scene = new Scene(regController.getView(), 500, 400);
        stage.setTitle("Student Registration");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}