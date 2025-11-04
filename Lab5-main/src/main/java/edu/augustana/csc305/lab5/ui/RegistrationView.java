package edu.augustana.csc305.lab5.ui;

import edu.augustana.csc305.lab5.Student;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

public class RegistrationView extends BorderPane {

    private final Button saveButton = new Button("Write to File");
    private final Button clearButton = new Button("Clear");
    private final Button loadButton = new Button("Read from File");

    private final ListView<Student> studentListView = new ListView<>();
    private final StudentInfoView studentInfoView = new StudentInfoView();

    public RegistrationView() {
        this.setLeft(new ScrollPane(studentListView));
        this.setCenter(studentInfoView);
        this.setBottom(buildButtonBox());
    }

    public void setStudentListContent(ObservableList<Student> content) {
        studentListView.setItems(content);
    }

    public Button getSaveButton() {
        return this.saveButton;
    }

    public Button getClearButton() {
        return this.clearButton;
    }

    public Button getLoadButton() {
        return this.loadButton;
    }

    public Button getAddStudentButton() {
        return studentInfoView.getAddButton();
    }

    public Student buildStudent() {
        return studentInfoView.buildStudent();
    }

    public ListView<Student> getStudentListView() {
        return studentListView;
    }

    private HBox buildButtonBox() {
        HBox buttonBox = new HBox(this.saveButton, this.clearButton, this.loadButton);
        buttonBox.setSpacing(7);
        buttonBox.setPadding(new Insets(10, 10, 10, 10));
        buttonBox.setAlignment(Pos.CENTER);
        return buttonBox;
    }
}
