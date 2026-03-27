module algebraforge.engineering1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires devtoolsfx.gui;
    requires java.desktop;


    opens algebraforge.engineering1 to javafx.fxml;
    exports algebraforge.engineering1;
}