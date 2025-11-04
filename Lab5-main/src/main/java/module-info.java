module edu.augustana.csc305.lab5 {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.base;
    requires com.google.gson;

    exports edu.augustana.csc305.lab5;
    exports edu.augustana.csc305.lab5.ui;
    exports edu.augustana.csc305.lab5.serialization;

    opens edu.augustana.csc305.lab5;
    opens edu.augustana.csc305.lab5.serialization to com.google.gson;
}