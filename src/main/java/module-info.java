module devnsko.javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens devnsko.javafx to javafx.fxml;
    exports devnsko.javafx;
}
